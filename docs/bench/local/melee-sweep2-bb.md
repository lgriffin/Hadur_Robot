# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.9 | 159 / 280 | 1.73 | 20.2% | 51382 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.2% | 159 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 94 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.4 | 11.2% | 4 |
| sgp.JollyNinja 3.53 | 4.0 | 11.2% | 17 |
| lorneswork.Predator 1.0 | 5.3 | 9.6% | 2 |
| mz.MicroGodMelee 1 | 5.4 | 9.6% | 3 |
| adt.Ar2 1.0 | 7.0 | 7.6% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.3% | 0 |
| skm.butterfly 1.0 | 9.1 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 9.9 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 93.3 | 25 / 35 | 6188 |
| 2 | 1 | 70.4 | 88.6 | 18 / 35 | 6398 |
| 3 | 1 | 71.3 | 92.4 | 20 / 35 | 6493 |
| 4 | 1 | 71.2 | 92.1 | 17 / 35 | 6789 |
| 5 | 1 | 71.7 | 93.7 | 22 / 35 | 6765 |
| 6 | 1 | 70.9 | 92.7 | 21 / 35 | 6161 |
| 7 | 1 | 70.6 | 92.1 | 18 / 35 | 6168 |
| 8 | 1 | 70.6 | 90.5 | 18 / 35 | 6420 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 180 | 63% |
| sgp.JollyNinja 3.53 | 29 | 72% |
| lorneswork.Predator 1.0 | 9 | 78% |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 88% |
| adt.Ar2 1.0 | 5 | 100% |
| mz.MicroGodMelee 1 | 5 | 100% |

Hadur died in 122 of 280 rounds, at a mean tick of 1344. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 83 | 68% | 199 |
| sgp.JollyNinja 3.53 | 14 | 11% | 28 |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 8% | 15 |
| lorneswork.Predator 1.0 | 7 | 6% | 17 |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 2% | 4 |
| mz.MicroGodMelee 1 | 2 | 2% | 9 |
| adt.Ar2 1.0 | 2 | 2% | 7 |
| skm.butterfly 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 179536 melee ticks, 349073 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54530 sent, 48335 reached their opponent, 9770 virtual hits (20.2% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.2 | 178 / 280 | 1.88 | 20.9% | 51954 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.9% | 178 |
| pulsar.PulsarMax 0.8.9 | 2.1 | 14.3% | 47 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.9% | 23 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 11.0% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.0% | 13 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.7% | 1 |
| Noran.BitchingElk 0.054 | 6.9 | 7.9% | 7 |
| sch.Simone 0.3d | 7.1 | 7.6% | 10 |
| stelo.PatternRobot 1.0 | 9.0 | 4.6% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 88.9 | 20 / 35 | 6460 |
| 2 | 1 | 69.8 | 85.7 | 19 / 35 | 6195 |
| 3 | 1 | 70.0 | 86.7 | 19 / 35 | 6152 |
| 4 | 1 | 71.7 | 91.7 | 20 / 35 | 6554 |
| 5 | 1 | 73.0 | 93.3 | 27 / 35 | 6922 |
| 6 | 1 | 71.2 | 88.9 | 23 / 35 | 6302 |
| 7 | 1 | 72.7 | 94.0 | 27 / 35 | 6790 |
| 8 | 1 | 72.1 | 92.4 | 23 / 35 | 6579 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 84 | 68% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 59 | 83% |
| com.cohesiva.robocode.ManOwaR 1.0 | 34 | 79% |
| Noran.BitchingElk 0.054 | 20 | 85% |
| sch.Simone 0.3d | 14 | 71% |
| lrem.micro.SpikeSoldier 0.4 | 12 | 83% |
| fnc.bandit.Bandit 5.2.0 | 7 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 38 | 37% | 81 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 20 | 19% | 73 |
| com.cohesiva.robocode.ManOwaR 1.0 | 16 | 15% | 48 |
| sch.Simone 0.3d | 11 | 11% | 23 |
| lrem.micro.SpikeSoldier 0.4 | 7 | 7% | 16 |
| Noran.BitchingElk 0.054 | 6 | 6% | 24 |
| stelo.PatternRobot 1.0 | 3 | 3% | 7 |
| fnc.bandit.Bandit 5.2.0 | 1 | 1% | 7 |
| fullsail.SweetTea 1.1 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 217778 melee ticks, 71288 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 72633 sent, 66686 reached their opponent, 12053 virtual hits (18.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.1 | 252 / 280 | 1.44 | 23.0% | 65095 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.0% | 252 |
| radnor.DoctorBob 1.42 | 2.3 | 13.7% | 9 |
| vuen.Cake 2.51 | 3.0 | 12.7% | 12 |
| kawigi.nano.Lib 1.0 | 3.8 | 11.7% | 5 |
| urdos.URDOS 1.3 | 5.4 | 8.0% | 1 |
| adt.Ar1 2.1 | 5.9 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 7.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.3 | 6.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.3% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.5 | 32 / 35 | 7743 |
| 2 | 1 | 74.0 | 97.8 | 33 / 35 | 8146 |
| 3 | 1 | 72.5 | 92.4 | 29 / 35 | 7796 |
| 4 | 1 | 72.3 | 89.8 | 30 / 35 | 7803 |
| 5 | 1 | 73.4 | 93.3 | 31 / 35 | 8389 |
| 6 | 1 | 73.6 | 94.3 | 31 / 35 | 8318 |
| 7 | 1 | 74.6 | 96.8 | 33 / 35 | 8552 |
| 8 | 1 | 74.5 | 99.0 | 33 / 35 | 8348 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 111 | 95% |
| radnor.DoctorBob 1.42 | 106 | 100% |
| kawigi.nano.Lib 1.0 | 25 | 100% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| adt.Ar1 2.1 | 4 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 50% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 574. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 6 | 21% | 104 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 18% | 6 |
| radnor.DoctorBob 1.42 | 4 | 14% | 86 |
| kawigi.nano.Lib 1.0 | 4 | 14% | 36 |
| urdos.URDOS 1.3 | 4 | 14% | 9 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 7% | 5 |
| oa.weak.FlyMk1 0.1 | 1 | 4% | 19 |
| adt.Ar1 2.1 | 1 | 4% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 4% | 3 |

Posture (Hadur's M records, 264 rounds): 154677 melee ticks, 48721 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 43 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45688 sent, 39544 reached their opponent, 12415 virtual hits (31.4% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 192 over 8 battles (24.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 88.7 | 100 / 280 | 2.01 | 19.6% | 54096 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.1% | 166 |
| hadur117.Hadur 3.27.1bb | 2.0 | 19.6% | 100 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 9 |
| TNT.TNT 0.99.1 | 4.1 | 10.7% | 6 |
| josago.Jorgito 0.16 | 4.9 | 8.9% | 0 |
| css.Delitioner 0.11 | 6.3 | 6.9% | 0 |
| tj.zombie1n 1.0.1 | 6.9 | 6.2% | 1 |
| rampancy.Durandal 2.1d | 7.9 | 5.1% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.9% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.1 | 91.4 | 13 / 35 | 6884 |
| 2 | 2 | 71.0 | 89.8 | 11 / 35 | 6862 |
| 3 | 2 | 70.0 | 87.3 | 10 / 35 | 6599 |
| 4 | 2 | 70.6 | 88.3 | 10 / 35 | 6744 |
| 5 | 2 | 71.3 | 90.2 | 15 / 35 | 6962 |
| 6 | 2 | 71.2 | 89.5 | 18 / 35 | 6705 |
| 7 | 2 | 71.1 | 87.9 | 10 / 35 | 7178 |
| 8 | 2 | 69.5 | 85.4 | 13 / 35 | 6162 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 171 | 35% |
| apc.LeeroyJenkins2 1.0 | 22 | 91% |
| TNT.TNT 0.99.1 | 16 | 88% |
| tj.zombie1n 1.0.1 | 3 | 67% |
| josago.Jorgito 0.16 | 3 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 182 of 280 rounds, at a mean tick of 2092. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 127 | 70% | 187 |
| apc.LeeroyJenkins2 1.0 | 27 | 15% | 50 |
| TNT.TNT 0.99.1 | 13 | 7% | 24 |
| josago.Jorgito 0.16 | 8 | 4% | 9 |
| css.Delitioner 0.11 | 3 | 2% | 6 |
| tj.zombie1n 1.0.1 | 2 | 1% | 3 |
| rampancy.Durandal 2.1d | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 247882 melee ticks, 333934 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 72842 sent, 66652 reached their opponent, 10152 virtual hits (15.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 8 battles (28.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 83.2 | 92 / 280 | 2.51 | 17.6% | 41602 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.5 | 17.6% | 92 |
| cb.fire.Firestarter 2.0f | 1.9 | 17.1% | 115 |
| justin.DemonicRage 3.4 | 2.6 | 16.7% | 60 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 9 |
| ms.Ares 0.19 | 5.3 | 9.3% | 1 |
| axeBots.HataMoto 3.09 | 5.8 | 9.0% | 3 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.6% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 83.5 | 11 / 35 | 5034 |
| 2 | 1 | 68.0 | 84.1 | 12 / 35 | 4980 |
| 3 | 1 | 69.0 | 85.7 | 14 / 35 | 5374 |
| 4 | 1 | 68.8 | 83.5 | 12 / 35 | 5784 |
| 5 | 1 | 68.3 | 83.8 | 14 / 35 | 5426 |
| 6 | 2 | 66.7 | 79.7 | 8 / 35 | 5153 |
| 7 | 1 | 67.9 | 83.8 | 12 / 35 | 4944 |
| 8 | 3 | 66.5 | 81.6 | 9 / 35 | 4907 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 77 | 68% |
| cb.fire.Firestarter 2.0f | 58 | 26% |
| wompi.Numbat 2.1 | 19 | 84% |
| axeBots.HataMoto 3.09 | 10 | 80% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 1103. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 77 | 41% | 100 |
| justin.DemonicRage 3.4 | 65 | 35% | 110 |
| wompi.Numbat 2.1 | 24 | 13% | 38 |
| axeBots.HataMoto 3.09 | 11 | 6% | 19 |
| ms.Ares 0.19 | 6 | 3% | 8 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 206847 melee ticks, 101092 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 65 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59763 sent, 53332 reached their opponent, 9072 virtual hits (17.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.6 | 222 / 280 | 1.49 | 22.0% | 54121 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.0% | 222 |
| jekl.StoneGhost 0.7 | 2.1 | 14.0% | 14 |
| origin.SleepSiphon 1.7b | 2.9 | 13.4% | 34 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 10.9% | 3 |
| mld.Wisdom 1.0 | 4.8 | 10.5% | 3 |
| gg.Wolverine 2.0 | 6.0 | 8.4% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.7% | 3 |
| spinnercat.Omen 1.0 | 8.1 | 5.9% | 0 |
| DBall.NUKE 0.1 | 8.6 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.9 | 30 / 35 | 6652 |
| 2 | 1 | 72.6 | 94.0 | 27 / 35 | 6778 |
| 3 | 1 | 71.8 | 91.4 | 24 / 35 | 6501 |
| 4 | 1 | 72.7 | 94.9 | 26 / 35 | 6634 |
| 5 | 1 | 73.9 | 97.8 | 31 / 35 | 6981 |
| 6 | 1 | 72.9 | 94.0 | 29 / 35 | 6813 |
| 7 | 1 | 73.0 | 95.2 | 27 / 35 | 6870 |
| 8 | 1 | 72.8 | 93.3 | 28 / 35 | 6892 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 101 | 94% |
| origin.SleepSiphon 1.7b | 88 | 91% |
| pe.minimelee.SandboxMiniMelee 1.1 | 17 | 88% |
| gg.Wolverine 2.0 | 13 | 92% |
| ers.nano.hawk.HawkLA 3.0m | 11 | 82% |
| mld.Wisdom 1.0 | 10 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 21 | 35% | 99 |
| origin.SleepSiphon 1.7b | 19 | 32% | 89 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 13% | 25 |
| mld.Wisdom 1.0 | 5 | 8% | 27 |
| ers.nano.hawk.HawkLA 3.0m | 4 | 7% | 18 |
| gg.Wolverine 2.0 | 2 | 3% | 14 |
| DBall.NUKE 0.1 | 0 | 0% | 7 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 182008 melee ticks, 64186 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54695 sent, 48638 reached their opponent, 11493 virtual hits (23.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 8 battles (22.8 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.2 | 96.9 | 225 / 280 | 1.28 | 23.5% | 64670 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.5% | 225 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 15.9% | 25 |
| rtk.Tachikoma 1.0 | 2.6 | 15.6% | 21 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.6% | 2 |
| franzor.Lizt 1.3.1 | 5.0 | 10.2% | 7 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.4% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 96.2 | 25 / 35 | 8015 |
| 2 | 1 | 75.7 | 97.8 | 29 / 35 | 8423 |
| 3 | 1 | 75.0 | 96.2 | 28 / 35 | 7748 |
| 4 | 1 | 75.4 | 96.8 | 30 / 35 | 8188 |
| 5 | 1 | 75.1 | 95.9 | 26 / 35 | 8132 |
| 6 | 1 | 75.0 | 96.2 | 27 / 35 | 8089 |
| 7 | 1 | 75.2 | 98.1 | 30 / 35 | 7778 |
| 8 | 1 | 75.7 | 98.1 | 30 / 35 | 8297 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 121 | 87% |
| rsalesc.melee.Monk 0.3.6c | 77 | 77% |
| oog.melee.CapuletDroid 1.1 | 33 | 100% |
| franzor.Lizt 1.3.1 | 32 | 81% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 1500. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 26 | 47% | 125 |
| rsalesc.melee.Monk 0.3.6c | 21 | 38% | 94 |
| franzor.Lizt 1.3.1 | 6 | 11% | 3 |
| oog.melee.CapuletDroid 1.1 | 1 | 2% | 43 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 10 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 3 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 226941 melee ticks, 160781 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65731 sent, 59742 reached their opponent, 12232 virtual hits (20.5% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 94.3 | 220 / 280 | 1.51 | 21.5% | 49772 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.5% | 220 |
| tm.Yuugao 1.0 | 2.5 | 12.3% | 22 |
| shrub.Vapour v159 | 3.1 | 12.0% | 17 |
| Krabb.sliNk.Garm 0.9u | 3.9 | 11.1% | 12 |
| com.spp.robocode.MostlyHarmless 010 | 4.6 | 10.1% | 7 |
| jwst.DAD.DarkAndDarker 1.1 | 6.4 | 8.4% | 1 |
| m3thos.Eva00 1.1 | 6.5 | 8.0% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.4 | 6.0% | 0 |
| SHAM.WOW 1.4 | 9.1 | 5.4% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.8 | 29 / 35 | 6541 |
| 2 | 1 | 71.7 | 93.0 | 26 / 35 | 6348 |
| 3 | 1 | 73.1 | 99.0 | 33 / 35 | 6338 |
| 4 | 1 | 72.5 | 96.2 | 31 / 35 | 6024 |
| 5 | 1 | 71.0 | 92.4 | 27 / 35 | 5812 |
| 6 | 1 | 71.1 | 92.7 | 26 / 35 | 6218 |
| 7 | 1 | 70.6 | 89.2 | 24 / 35 | 6348 |
| 8 | 1 | 71.2 | 94.9 | 24 / 35 | 6143 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 70 | 90% |
| shrub.Vapour v159 | 47 | 81% |
| com.spp.robocode.MostlyHarmless 010 | 45 | 96% |
| Krabb.sliNk.Garm 0.9u | 45 | 91% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 94% |
| m3thos.Eva00 1.1 | 12 | 100% |
| SHAM.WOW 1.4 | 5 | 100% |
| qualidafial.MajorDick 1.0.1 | 3 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Krabb.sliNk.Garm 0.9u | 17 | 28% | 47 |
| shrub.Vapour v159 | 14 | 23% | 57 |
| tm.Yuugao 1.0 | 13 | 21% | 78 |
| com.spp.robocode.MostlyHarmless 010 | 9 | 15% | 45 |
| m3thos.Eva00 1.1 | 4 | 7% | 14 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 5% | 23 |
| SHAM.WOW 1.4 | 1 | 2% | 8 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 6 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 184841 melee ticks, 61232 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 65 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58725 sent, 52523 reached their opponent, 10221 virtual hits (19.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 79.2 | 113 / 280 | 2.88 | 17.0% | 36831 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.4 | 17.0% | 113 |
| positive.Portia 1.26e | 1.8 | 16.9% | 106 |
| kc.micro.Figment 1.0 | 2.9 | 14.1% | 32 |
| yagami.Tidus 0.11 | 4.3 | 10.9% | 4 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.0% | 14 |
| mc2.enemy.Original 0.9 | 5.9 | 8.9% | 8 |
| dft.Calliope 5.6 | 6.9 | 7.5% | 3 |
| step.nanoPri 1.0 | 8.1 | 5.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.7 | 77.5 | 13 / 35 | 4669 |
| 2 | 2 | 64.8 | 75.9 | 12 / 35 | 4112 |
| 3 | 2 | 65.6 | 75.2 | 15 / 35 | 4538 |
| 4 | 2 | 66.3 | 81.9 | 10 / 35 | 4505 |
| 5 | 1 | 67.9 | 83.8 | 15 / 35 | 5019 |
| 6 | 1 | 65.8 | 75.6 | 17 / 35 | 4504 |
| 7 | 1 | 66.9 | 80.3 | 16 / 35 | 4621 |
| 8 | 1 | 67.5 | 83.2 | 15 / 35 | 4863 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 90 | 60% |
| kc.micro.Figment 1.0 | 36 | 72% |
| mc2.enemy.Original 0.9 | 13 | 92% |
| yagami.Tidus 0.11 | 9 | 89% |
| pedersen.Grishnakh 1.0 | 9 | 56% |
| dft.Calliope 5.6 | 6 | 83% |
| robar.nano.Assertive_Melee 0.2 | 2 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 167 of 280 rounds, at a mean tick of 780. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 35% | 108 |
| kc.micro.Figment 1.0 | 37 | 22% | 68 |
| yagami.Tidus 0.11 | 20 | 12% | 26 |
| pedersen.Grishnakh 1.0 | 16 | 10% | 19 |
| mc2.enemy.Original 0.9 | 13 | 8% | 25 |
| robar.nano.Assertive_Melee 0.2 | 11 | 7% | 14 |
| dft.Calliope 5.6 | 6 | 4% | 14 |
| step.nanoPri 1.0 | 3 | 2% | 4 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 185667 melee ticks, 70332 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 69 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 69 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58750 sent, 52890 reached their opponent, 8620 virtual hits (16.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.2 | 245 / 280 | 1.25 | 22.4% | 55390 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.4% | 245 |
| DTF.Kludgy 1.2b | 2.5 | 13.7% | 13 |
| ne.Chimera 1.2 | 2.9 | 13.0% | 9 |
| ejb.Polaris 1.0.1 | 3.6 | 12.4% | 10 |
| vStar.RAFzilla 2.15 | 5.1 | 9.7% | 2 |
| tvv.micro.Antares 1.1.1 | 5.9 | 9.1% | 1 |
| sam.Samspin 1.0 | 7.6 | 5.3% | 0 |
| kurios.DOSexe .9b | 7.9 | 5.4% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.8 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 98.4 | 34 / 35 | 7037 |
| 2 | 1 | 73.2 | 97.5 | 30 / 35 | 6897 |
| 3 | 1 | 73.8 | 99.4 | 34 / 35 | 7053 |
| 4 | 1 | 73.4 | 97.8 | 30 / 35 | 6914 |
| 5 | 1 | 72.8 | 95.9 | 28 / 35 | 7029 |
| 6 | 1 | 72.5 | 95.2 | 28 / 35 | 6754 |
| 7 | 1 | 73.3 | 96.8 | 32 / 35 | 6949 |
| 8 | 1 | 72.7 | 96.8 | 29 / 35 | 6757 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 84 | 94% |
| ejb.Polaris 1.0.1 | 66 | 98% |
| ne.Chimera 1.2 | 66 | 89% |
| vStar.RAFzilla 2.15 | 23 | 96% |
| tvv.micro.Antares 1.1.1 | 13 | 100% |
| kurios.DOSexe .9b | 5 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 816. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 15 | 43% | 87 |
| ne.Chimera 1.2 | 12 | 34% | 55 |
| ejb.Polaris 1.0.1 | 3 | 9% | 69 |
| vStar.RAFzilla 2.15 | 3 | 9% | 27 |
| kurios.DOSexe .9b | 2 | 6% | 23 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 13 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |
| sam.Samspin 1.0 | 0 | 0% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 181598 melee ticks, 69625 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 98 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56898 sent, 50776 reached their opponent, 10137 virtual hits (20.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 86.5 | 153 / 280 | 2.21 | 18.9% | 41148 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.9% | 153 |
| rz.Aleph 0.34 | 2.1 | 15.3% | 66 |
| cx.mini.Nimrod 0.55 | 2.9 | 13.2% | 29 |
| djc.DynaBot 0.1.1 | 4.0 | 11.0% | 15 |
| rdt199.Warlord 0.73 | 5.4 | 8.8% | 7 |
| br2.MobyDickBot 1.6 | 5.9 | 8.3% | 8 |
| uji.YellohFellah 1.0 | 7.1 | 7.4% | 2 |
| KiraNL.Chupacabra 0.4 | 7.6 | 6.9% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.5% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 85.4 | 19 / 35 | 5199 |
| 2 | 1 | 68.6 | 87.0 | 18 / 35 | 5222 |
| 3 | 1 | 69.0 | 87.9 | 18 / 35 | 5331 |
| 4 | 1 | 67.3 | 84.1 | 15 / 35 | 4850 |
| 5 | 1 | 70.1 | 90.5 | 23 / 35 | 5357 |
| 6 | 1 | 67.5 | 83.2 | 18 / 35 | 5127 |
| 7 | 1 | 69.8 | 90.8 | 24 / 35 | 5062 |
| 8 | 1 | 67.6 | 83.5 | 18 / 35 | 5000 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 85 | 76% |
| cx.mini.Nimrod 0.55 | 47 | 74% |
| djc.DynaBot 0.1.1 | 24 | 83% |
| br2.MobyDickBot 1.6 | 11 | 100% |
| uji.YellohFellah 1.0 | 10 | 100% |
| rdt199.Warlord 0.73 | 9 | 89% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 127 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 49 | 39% | 110 |
| cx.mini.Nimrod 0.55 | 29 | 23% | 58 |
| djc.DynaBot 0.1.1 | 19 | 15% | 39 |
| rdt199.Warlord 0.73 | 15 | 12% | 29 |
| br2.MobyDickBot 1.6 | 5 | 4% | 15 |
| KiraNL.Chupacabra 0.4 | 5 | 4% | 8 |
| uji.YellohFellah 1.0 | 2 | 2% | 12 |
| stelo.MirrorNano 1.3 | 2 | 2% | 6 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 198147 melee ticks, 53178 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62245 sent, 55999 reached their opponent, 8276 virtual hits (14.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 87.3 | 178 / 280 | 2.14 | 19.3% | 39601 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.3% | 178 |
| nat.PallasHawk 1.0 | 2.6 | 12.7% | 39 |
| bts.wiki.RipCurl 0.9b | 2.8 | 12.8% | 24 |
| darkcanuck.Leon 1.01 | 3.9 | 12.2% | 23 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.6% | 11 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 1 |
| cs.sheldor.Talon 1.1 | 7.4 | 6.8% | 1 |
| jp.Perpy 16.0 | 8.3 | 6.2% | 1 |
| jaybot.bots.Oddball 4.0 | 8.9 | 5.6% | 1 |
| stuff.Vlad 0.1 | 9.5 | 5.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 86.0 | 25 / 35 | 4693 |
| 2 | 1 | 68.7 | 84.1 | 22 / 35 | 5329 |
| 3 | 1 | 68.9 | 87.3 | 23 / 35 | 4766 |
| 4 | 1 | 69.1 | 88.9 | 19 / 35 | 5025 |
| 5 | 1 | 69.3 | 89.8 | 22 / 35 | 4693 |
| 6 | 1 | 69.6 | 87.6 | 22 / 35 | 5337 |
| 7 | 1 | 67.9 | 85.7 | 19 / 35 | 4695 |
| 8 | 1 | 69.7 | 89.2 | 26 / 35 | 5063 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 61 | 82% |
| nat.PallasHawk 1.0 | 58 | 71% |
| darkcanuck.Leon 1.01 | 45 | 87% |
| brainfade.melee.Genghis 0.36 | 26 | 100% |
| jrm.Test0 1.0 | 14 | 100% |
| jp.Perpy 16.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 3 | 67% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| stuff.Vlad 0.1 | 1 | 0% |

Hadur died in 103 of 280 rounds, at a mean tick of 655. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 29 | 28% | 75 |
| bts.wiki.RipCurl 0.9b | 27 | 26% | 68 |
| jrm.Test0 1.0 | 16 | 16% | 26 |
| darkcanuck.Leon 1.01 | 12 | 12% | 57 |
| brainfade.melee.Genghis 0.36 | 9 | 9% | 28 |
| cs.sheldor.Talon 1.1 | 5 | 5% | 8 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 8 |
| stuff.Vlad 0.1 | 2 | 2% | 8 |
| jp.Perpy 16.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 163135 melee ticks, 44169 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54091 sent, 47847 reached their opponent, 8504 virtual hits (17.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 268 over 8 battles (33.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 81.9 | 108 / 280 | 2.63 | 16.9% | 39172 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.6 | 16.9% | 108 |
| ags.Glacier 0.2.11 | 2.1 | 16.2% | 55 |
| mn.Combat 3.25.0 | 2.3 | 16.0% | 91 |
| shinh.Entangled 0.3 | 4.3 | 11.8% | 15 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.6% | 11 |
| apc.Colossus2 0.17 | 6.1 | 8.0% | 1 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 0 |
| maribo.FollowFire 1 | 8.3 | 4.9% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 78.4 | 10 / 35 | 4716 |
| 2 | 2 | 65.3 | 81.6 | 9 / 35 | 4417 |
| 3 | 1 | 67.4 | 82.5 | 16 / 35 | 5078 |
| 4 | 1 | 68.5 | 87.3 | 14 / 35 | 5284 |
| 5 | 1 | 66.3 | 81.3 | 15 / 35 | 4805 |
| 6 | 3 | 64.2 | 72.4 | 11 / 35 | 4606 |
| 7 | 2 | 67.1 | 82.5 | 13 / 35 | 5111 |
| 8 | 1 | 69.0 | 89.2 | 20 / 35 | 5155 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 68 | 57% |
| ags.Glacier 0.2.11 | 62 | 63% |
| shinh.Entangled 0.3 | 20 | 80% |
| gh.micro.Gruweltje 0.7 | 12 | 75% |
| apc.Colossus2 0.17 | 2 | 100% |
| ayk.WallHugger 1.0 | 1 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 173 of 280 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 63 | 36% | 98 |
| mn.Combat 3.25.0 | 52 | 30% | 88 |
| shinh.Entangled 0.3 | 23 | 13% | 46 |
| gh.micro.Gruweltje 0.7 | 11 | 6% | 24 |
| stelo.Wang 1.0 | 11 | 6% | 12 |
| maribo.FollowFire 1 | 9 | 5% | 9 |
| apc.Colossus2 0.17 | 2 | 1% | 2 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 184974 melee ticks, 70842 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 85 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 85 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 52041 sent, 45347 reached their opponent, 7515 virtual hits (16.6% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 98.6 | 262 / 280 | 1.11 | 26.0% | 59244 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 26.0% | 262 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.0% | 9 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.2% | 4 |
| Lo_Ian.Gandalf_V4 4.0 | 4.1 | 10.3% | 2 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.5 | 9.4% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.8 | 9.1% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.1 | 9.3% | 0 |
| pa.Improved 1.0 | 8.0 | 6.9% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 99.3 | 33 / 35 | 7595 |
| 2 | 1 | 74.0 | 96.1 | 29 / 35 | 7234 |
| 3 | 1 | 75.5 | 100.0 | 35 / 35 | 7744 |
| 4 | 1 | 74.1 | 98.6 | 32 / 35 | 6980 |
| 5 | 1 | 75.0 | 98.9 | 33 / 35 | 7785 |
| 6 | 1 | 74.5 | 98.9 | 33 / 35 | 7363 |
| 7 | 1 | 74.7 | 99.3 | 34 / 35 | 7295 |
| 8 | 1 | 74.2 | 97.9 | 33 / 35 | 7248 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 141 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 53 | 94% |
| sheldor.micro.PointInLineRRAL 1.0 | 37 | 97% |
| pa.Improved 1.0 | 15 | 93% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 8 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 6 | 100% |

Hadur died in 18 of 280 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 56% | 129 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 22% | 54 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 11% | 39 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 6% | 15 |
| pa.Improved 1.0 | 1 | 6% | 10 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 12 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 10 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 155308 melee ticks, 69275 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 43864 sent, 38570 reached their opponent, 11191 virtual hits (29.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.0 | 219 / 280 | 1.54 | 22.2% | 55585 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.2% | 219 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.4% | 17 |
| mld.DustBunny 3.8 | 3.0 | 13.0% | 9 |
| emp.Yngwie 1.11 | 3.5 | 12.2% | 23 |
| kawigi.robot.Girl 1.2 | 5.4 | 8.8% | 10 |
| cb.nano.Insomnia 1.0 | 5.6 | 8.7% | 1 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.7% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.3% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.7% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.7 | 26 / 35 | 6943 |
| 2 | 1 | 71.0 | 89.8 | 24 / 35 | 6307 |
| 3 | 1 | 74.1 | 98.1 | 30 / 35 | 7170 |
| 4 | 1 | 73.1 | 94.3 | 26 / 35 | 7162 |
| 5 | 1 | 73.9 | 97.1 | 31 / 35 | 7218 |
| 6 | 1 | 73.2 | 95.9 | 29 / 35 | 6951 |
| 7 | 1 | 72.7 | 92.7 | 28 / 35 | 6919 |
| 8 | 1 | 72.1 | 90.2 | 25 / 35 | 6915 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 94 | 85% |
| kawigi.micro.Shiz 1.1 | 56 | 96% |
| mld.DustBunny 3.8 | 53 | 94% |
| kawigi.robot.Girl 1.2 | 28 | 86% |
| divineomega.TrialBot 0.003 | 3 | 100% |
| cb.nano.Insomnia 1.0 | 2 | 50% |
| lambdaxy.TBot 0.1 | 2 | 100% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 1001. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 22 | 36% | 111 |
| mld.DustBunny 3.8 | 11 | 18% | 54 |
| kawigi.micro.Shiz 1.1 | 10 | 16% | 52 |
| kawigi.robot.Girl 1.2 | 6 | 10% | 19 |
| cb.nano.Insomnia 1.0 | 4 | 7% | 9 |
| divineomega.TrialBot 0.003 | 3 | 5% | 15 |
| lambdaxy.TBot 0.1 | 3 | 5% | 11 |
| Grystrion.TrackerWO 1.0 | 2 | 3% | 7 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 206792 melee ticks, 75307 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64156 sent, 58089 reached their opponent, 10599 virtual hits (18.2% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.0 | 230 / 280 | 1.45 | 22.8% | 58546 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.8% | 230 |
| gh.Griezel 0.5.2 | 2.1 | 15.2% | 30 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.6% | 3 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.4% | 14 |
| bvh.fnr.Fenrir 0.36l | 5.1 | 9.1% | 0 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.4% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.2% | 2 |
| asd.Cthulhu 1.3 | 8.6 | 4.8% | 0 |
| repositorio.NanoStep 1.0 | 9.1 | 4.2% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.3 | 27 / 35 | 7271 |
| 2 | 1 | 73.9 | 95.2 | 30 / 35 | 7260 |
| 3 | 1 | 74.5 | 98.1 | 31 / 35 | 7560 |
| 4 | 1 | 73.4 | 94.3 | 28 / 35 | 7224 |
| 5 | 1 | 73.5 | 93.3 | 27 / 35 | 7341 |
| 6 | 1 | 73.4 | 94.0 | 28 / 35 | 7273 |
| 7 | 1 | 73.6 | 95.9 | 29 / 35 | 7084 |
| 8 | 1 | 74.0 | 94.6 | 30 / 35 | 7533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 108 | 90% |
| techdude.forest.FlamingForest 1.1 | 77 | 91% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 97% |
| bvh.fnr.Fenrir 0.36l | 14 | 100% |
| stelo.IntrinsicVolatility 1.4 | 10 | 100% |
| tvv.nano.Polaris 1.2 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1010. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 20 | 39% | 120 |
| techdude.forest.FlamingForest 1.1 | 12 | 24% | 68 |
| bvh.fnr.Fenrir 0.36l | 9 | 18% | 25 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 6 | 12% | 39 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 12 |
| asd.Cthulhu 1.3 | 2 | 4% | 3 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 6 |
| repositorio.NanoStep 1.0 | 0 | 0% | 4 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 220804 melee ticks, 98360 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68523 sent, 62584 reached their opponent, 11320 virtual hits (18.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.1 | 219 / 280 | 1.53 | 22.8% | 61077 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.8% | 219 |
| et.Predator 1.8 | 2.1 | 13.3% | 19 |
| oog.melee.Mercutio 1.0 | 3.4 | 12.4% | 17 |
| cx.BlestPain 1.41 | 3.5 | 11.9% | 19 |
| ahf.NanoAndrew .4 | 5.6 | 9.3% | 2 |
| maribo.melee.BMV 0.1 | 5.9 | 8.9% | 2 |
| nic.Nicator 2.4 | 6.5 | 8.0% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.8% | 1 |
| tex.Longbot 0.4 | 8.8 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.0 | 26 / 35 | 7286 |
| 2 | 1 | 73.9 | 95.2 | 28 / 35 | 7724 |
| 3 | 1 | 73.3 | 91.7 | 27 / 35 | 7602 |
| 4 | 1 | 74.1 | 95.6 | 29 / 35 | 7813 |
| 5 | 1 | 73.6 | 94.3 | 28 / 35 | 7784 |
| 6 | 1 | 74.2 | 95.2 | 27 / 35 | 7980 |
| 7 | 1 | 73.3 | 95.2 | 27 / 35 | 7348 |
| 8 | 1 | 73.5 | 92.4 | 27 / 35 | 7540 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 94 | 89% |
| oog.melee.Mercutio 1.0 | 68 | 82% |
| cx.BlestPain 1.41 | 57 | 84% |
| maribo.melee.BMV 0.1 | 15 | 87% |
| ahf.NanoAndrew .4 | 13 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 5 | 80% |

Hadur died in 62 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 16 | 26% | 60 |
| cx.BlestPain 1.41 | 15 | 24% | 81 |
| et.Predator 1.8 | 14 | 23% | 79 |
| maribo.melee.BMV 0.1 | 8 | 13% | 19 |
| ahf.NanoAndrew .4 | 3 | 5% | 21 |
| nic.Nicator 2.4 | 2 | 3% | 8 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 3% | 7 |
| tex.Longbot 0.4 | 2 | 3% | 4 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 198741 melee ticks, 129863 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 80 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63292 sent, 57315 reached their opponent, 12876 virtual hits (22.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.5 | 243 / 280 | 1.36 | 24.8% | 50463 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.8% | 243 |
| uji.DBH 1.1 | 2.5 | 13.0% | 9 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.3% | 16 |
| sigterm.Sigterm 1.0 | 4.4 | 10.1% | 4 |
| ratosh.Nobo 0.21 | 5.1 | 9.5% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 8.9% | 3 |
| spinnercat.Robovirus 2.718 | 6.5 | 8.8% | 1 |
| stelo.WangRobot 1.0 | 8.1 | 6.0% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.9 | 5.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.0 | 29 / 35 | 6228 |
| 2 | 1 | 73.6 | 96.4 | 31 / 35 | 6533 |
| 3 | 1 | 72.4 | 93.6 | 29 / 35 | 6263 |
| 4 | 1 | 72.5 | 93.2 | 30 / 35 | 6116 |
| 5 | 1 | 73.6 | 96.4 | 31 / 35 | 6435 |
| 6 | 1 | 73.0 | 97.5 | 31 / 35 | 6193 |
| 7 | 1 | 72.3 | 95.0 | 31 / 35 | 5960 |
| 8 | 1 | 74.0 | 97.1 | 31 / 35 | 6735 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 88 | 95% |
| agd.Mooserwirt2 2.7 | 71 | 97% |
| sigterm.Sigterm 1.0 | 42 | 98% |
| kawigi.mini.Fhqwhgads 1.1 | 16 | 94% |
| ratosh.Nobo 0.21 | 15 | 100% |
| stelo.WangRobot 1.0 | 11 | 100% |
| spinnercat.Robovirus 2.718 | 6 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 702. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 12 | 32% | 75 |
| uji.DBH 1.1 | 8 | 22% | 63 |
| sigterm.Sigterm 1.0 | 5 | 14% | 46 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 14% | 29 |
| spinnercat.Robovirus 2.718 | 3 | 8% | 13 |
| ratosh.Nobo 0.21 | 2 | 5% | 23 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 5% | 11 |
| stelo.WangRobot 1.0 | 0 | 0% | 18 |

Posture (Hadur's M records, 264 rounds): 164115 melee ticks, 67619 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 66 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 48795 sent, 43409 reached their opponent, 10603 virtual hits (24.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 99.4 | 271 / 280 | 1.06 | 23.8% | 58711 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.8% | 271 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.5% | 1 |
| mld.Infinity 2.2 | 4.1 | 11.1% | 2 |
| erdnis.Rover 0.3 | 4.3 | 10.6% | 2 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.4% | 0 |
| mbh.Mbh 0.1 | 7.1 | 7.2% | 0 |
| pac.ABC 2.1 | 8.3 | 6.1% | 0 |
| pbg.R2D2 1.0 | 8.6 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 97.5 | 33 / 35 | 7232 |
| 2 | 1 | 75.0 | 99.4 | 34 / 35 | 7551 |
| 3 | 1 | 75.1 | 100.0 | 35 / 35 | 7641 |
| 4 | 1 | 74.7 | 99.7 | 34 / 35 | 7112 |
| 5 | 1 | 74.8 | 99.7 | 34 / 35 | 7225 |
| 6 | 1 | 75.1 | 99.7 | 34 / 35 | 7419 |
| 7 | 1 | 74.8 | 99.7 | 34 / 35 | 7206 |
| 8 | 1 | 74.8 | 99.4 | 33 / 35 | 7325 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 174 | 98% |
| krillr.mini.JointStrike 2.0.0 | 40 | 98% |
| erdnis.Rover 0.3 | 21 | 95% |
| mld.Infinity 2.2 | 16 | 100% |
| patson.PatsonTestBot 1.0 | 11 | 100% |
| mbh.Mbh 0.1 | 6 | 100% |
| pac.ABC 2.1 | 6 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |

Hadur died in 9 of 280 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 4 | 44% | 75 |
| krillr.mini.JointStrike 2.0.0 | 2 | 22% | 44 |
| erdnis.Rover 0.3 | 2 | 22% | 33 |
| mld.Infinity 2.2 | 1 | 11% | 50 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 30 |
| mbh.Mbh 0.1 | 0 | 0% | 18 |
| pac.ABC 2.1 | 0 | 0% | 14 |
| pbg.R2D2 1.0 | 0 | 0% | 12 |

Posture (Hadur's M records, 265 rounds): 162344 melee ticks, 51788 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52601 sent, 46546 reached their opponent, 10693 virtual hits (23.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 8 battles (29.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.2 | 242 / 280 | 1.34 | 23.5% | 61128 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.5% | 242 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.0% | 21 |
| catcat20.Rabbit 0.001 | 3.8 | 10.8% | 8 |
| fwb.Nine 1.0.1 | 4.1 | 10.5% | 6 |
| nz.jdc.nano.GridFu 1.0 | 4.4 | 9.9% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.8 | 8.7% | 2 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.6% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.5% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 96.8 | 32 / 35 | 7884 |
| 2 | 1 | 74.0 | 93.0 | 27 / 35 | 7819 |
| 3 | 1 | 74.2 | 98.1 | 32 / 35 | 7350 |
| 4 | 1 | 73.7 | 95.6 | 28 / 35 | 7577 |
| 5 | 1 | 74.2 | 96.8 | 29 / 35 | 7639 |
| 6 | 1 | 74.9 | 97.1 | 32 / 35 | 8051 |
| 7 | 1 | 74.2 | 94.9 | 31 / 35 | 7721 |
| 8 | 1 | 73.8 | 97.5 | 31 / 35 | 7087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 148 | 94% |
| catcat20.Rabbit 0.001 | 48 | 92% |
| fwb.Nine 1.0.1 | 38 | 97% |
| nz.jdc.nano.GridFu 1.0 | 8 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 100% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 23 | 61% | 134 |
| catcat20.Rabbit 0.001 | 8 | 21% | 72 |
| fwb.Nine 1.0.1 | 6 | 16% | 17 |
| djdjdj.NanoSkunk10 1.0 | 1 | 3% | 4 |
| nz.jdc.nano.GridFu 1.0 | 0 | 0% | 26 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 9 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 9 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 201050 melee ticks, 76319 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61070 sent, 55099 reached their opponent, 12611 virtual hits (22.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.3 | 237 / 280 | 1.33 | 22.8% | 56584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.8% | 237 |
| eem.EvBot v4.6.16 | 2.0 | 15.3% | 29 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 9 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.4% | 3 |
| eld.Hmm 1.0 | 5.4 | 8.1% | 2 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.1 | 6.4% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.5% | 0 |
| el.JumpShoot 0.2 | 8.6 | 5.2% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 95.9 | 31 / 35 | 7469 |
| 2 | 1 | 73.1 | 94.6 | 28 / 35 | 6878 |
| 3 | 1 | 74.4 | 97.8 | 30 / 35 | 7412 |
| 4 | 1 | 73.5 | 96.2 | 30 / 35 | 7081 |
| 5 | 1 | 72.9 | 95.2 | 28 / 35 | 6715 |
| 6 | 1 | 74.1 | 98.7 | 32 / 35 | 7205 |
| 7 | 1 | 73.6 | 97.8 | 29 / 35 | 6958 |
| 8 | 1 | 73.2 | 94.3 | 29 / 35 | 6866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 181 | 91% |
| dummy.mini.Scimitar 1.01 | 40 | 85% |
| cf.RiO.RiOx 4.2.1 | 29 | 93% |
| eld.Hmm 1.0 | 11 | 91% |
| el.JumpShoot 0.2 | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 1174. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 20 | 47% | 131 |
| dummy.mini.Scimitar 1.01 | 10 | 23% | 74 |
| cf.RiO.RiOx 4.2.1 | 4 | 9% | 21 |
| PSW.Relentless 0.1 | 4 | 9% | 4 |
| eld.Hmm 1.0 | 3 | 7% | 35 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 5 |
| el.JumpShoot 0.2 | 1 | 2% | 2 |
| arthord.MannyPacquiao Beta | 0 | 0% | 6 |

Posture (Hadur's M records, 266 rounds): 222543 melee ticks, 112910 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 66 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62586 sent, 56530 reached their opponent, 10029 virtual hits (17.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 92.0 | 178 / 280 | 1.64 | 22.4% | 44007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.4% | 178 |
| pe.SandboxDT 2.71m | 2.4 | 15.9% | 53 |
| kvk.HebusLeTroll 0.35 | 2.6 | 15.2% | 30 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.8% | 16 |
| bigpete.Stewie 1.0 | 5.0 | 11.3% | 4 |
| yk.JahRoslav 1.1 | 6.4 | 6.2% | 0 |
| tad.Dalek98 0.98 | 7.3 | 5.6% | 0 |
| gg.Squaraus 0.6 | 7.6 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.7 | 18 / 35 | 5184 |
| 2 | 1 | 70.6 | 91.1 | 21 / 35 | 5157 |
| 3 | 1 | 69.6 | 85.7 | 19 / 35 | 5510 |
| 4 | 1 | 71.8 | 93.9 | 26 / 35 | 5577 |
| 5 | 1 | 72.4 | 95.4 | 25 / 35 | 5990 |
| 6 | 1 | 72.4 | 95.0 | 27 / 35 | 5631 |
| 7 | 1 | 71.5 | 93.9 | 24 / 35 | 5530 |
| 8 | 1 | 70.7 | 90.4 | 18 / 35 | 5428 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 74 | 64% |
| jlm.javaDisturbance 0.59 | 72 | 83% |
| kvk.HebusLeTroll 0.35 | 69 | 72% |
| bigpete.Stewie 1.0 | 22 | 86% |
| pbg.NinjaX 1.2 | 2 | 100% |

Hadur died in 103 of 280 rounds, at a mean tick of 984. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 46 | 45% | 105 |
| kvk.HebusLeTroll 0.35 | 28 | 27% | 60 |
| jlm.javaDisturbance 0.59 | 17 | 17% | 73 |
| bigpete.Stewie 1.0 | 8 | 8% | 26 |
| tad.Dalek98 0.98 | 2 | 2% | 6 |
| yk.JahRoslav 1.1 | 1 | 1% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 5 |
| gg.Squaraus 0.6 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 199882 melee ticks, 67200 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 30 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56893 sent, 51551 reached their opponent, 7787 virtual hits (15.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.7 | 98.2 | 264 / 280 | 1.16 | 24.4% | 63574 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.4% | 264 |
| pe.SandboxLump 1.52 | 2.1 | 15.1% | 12 |
| cre.Karolos 0.32 | 2.9 | 13.5% | 2 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 9.8% | 0 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.4% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.4 | 8.5% | 1 |
| cw.megas.Blade 0.8 | 6.9 | 8.1% | 0 |
| sample.Walls 1.0 | 7.8 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.3% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.3 | 99.7 | 34 / 35 | 8057 |
| 2 | 1 | 76.0 | 99.7 | 34 / 35 | 8034 |
| 3 | 1 | 76.2 | 99.4 | 33 / 35 | 8201 |
| 4 | 1 | 75.0 | 95.2 | 32 / 35 | 8062 |
| 5 | 1 | 76.1 | 99.7 | 34 / 35 | 7910 |
| 6 | 1 | 75.7 | 96.8 | 32 / 35 | 7873 |
| 7 | 1 | 75.3 | 98.7 | 33 / 35 | 7743 |
| 8 | 1 | 75.3 | 96.5 | 32 / 35 | 7694 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 118 | 95% |
| cre.Karolos 0.32 | 107 | 98% |
| stelo.RamTrackSurfer 1.2 | 20 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 9 | 100% |
| stelo.AreaTargetingBot 1.1 | 8 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 701. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 8 | 50% | 116 |
| cre.Karolos 0.32 | 3 | 19% | 81 |
| stelo.RamTrackSurfer 1.2 | 3 | 19% | 36 |
| stelo.AreaTargetingBot 1.1 | 1 | 6% | 16 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 6% | 8 |
| sample.Walls 1.0 | 0 | 0% | 7 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 149571 melee ticks, 60107 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 45113 sent, 39128 reached their opponent, 12536 virtual hits (32.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 87.3 | 158 / 280 | 2.14 | 19.2% | 43199 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.2% | 158 |
| rz.GlowBlowMelee 1.4 | 2.1 | 14.0% | 47 |
| davidalves.Phoenix 0.54 | 3.3 | 12.8% | 37 |
| florent.XSeries.X2 0.12 | 3.8 | 12.2% | 21 |
| pedersen.Ugluk 1.1.1 | 4.9 | 11.2% | 16 |
| oog.melee.Corsair 1.0 | 6.0 | 9.6% | 3 |
| lunchie.Lunchbox 0.93 | 7.5 | 5.7% | 0 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 5.8% | 1 |
| as.FrankTheTank 1.3 | 8.9 | 5.0% | 0 |
| evd.X1 0.01 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 92.1 | 22 / 35 | 5350 |
| 2 | 1 | 68.7 | 83.2 | 18 / 35 | 5448 |
| 3 | 1 | 69.3 | 87.6 | 17 / 35 | 5510 |
| 4 | 1 | 70.9 | 90.8 | 26 / 35 | 5472 |
| 5 | 1 | 68.8 | 85.1 | 18 / 35 | 5501 |
| 6 | 1 | 69.4 | 88.9 | 19 / 35 | 5355 |
| 7 | 1 | 69.4 | 88.9 | 20 / 35 | 5370 |
| 8 | 1 | 67.6 | 82.2 | 18 / 35 | 5193 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 74 | 74% |
| davidalves.Phoenix 0.54 | 50 | 70% |
| florent.XSeries.X2 0.12 | 38 | 84% |
| pedersen.Ugluk 1.1.1 | 26 | 73% |
| oog.melee.Corsair 1.0 | 13 | 100% |
| as.FrankTheTank 1.3 | 2 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 34 | 27% | 87 |
| davidalves.Phoenix 0.54 | 28 | 22% | 59 |
| florent.XSeries.X2 0.12 | 23 | 18% | 56 |
| pedersen.Ugluk 1.1.1 | 21 | 17% | 39 |
| oog.melee.Corsair 1.0 | 6 | 5% | 23 |
| stelo.SoJNanoMelee 1.1 | 5 | 4% | 5 |
| as.FrankTheTank 1.3 | 2 | 2% | 5 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 3 |
| evd.X1 0.01 | 1 | 1% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 177373 melee ticks, 74534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56559 sent, 50168 reached their opponent, 9412 virtual hits (18.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.9 | 190 / 280 | 2.09 | 19.8% | 40671 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.8% | 190 |
| voidious.mini.BrokenSword 2.0.3 | 2.6 | 13.1% | 25 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.5% | 12 |
| jdw.Hurricane 1.4 | 3.5 | 11.7% | 25 |
| ds.Oo 2.2 | 5.5 | 9.0% | 10 |
| gre.svman4.Morfeas 1.4.1 | 5.6 | 8.9% | 8 |
| awesomeness.Elite 1.0 | 7.5 | 7.4% | 5 |
| adt.Ar2 1.1 | 7.6 | 7.3% | 3 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.8% | 2 |
| amk.ChumbaMini 0.2 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.7 | 26 / 35 | 5143 |
| 2 | 1 | 69.6 | 88.3 | 25 / 35 | 4929 |
| 3 | 1 | 68.8 | 86.0 | 22 / 35 | 4771 |
| 4 | 1 | 68.5 | 83.5 | 22 / 35 | 4877 |
| 5 | 1 | 69.1 | 85.1 | 20 / 35 | 5242 |
| 6 | 1 | 69.1 | 87.9 | 21 / 35 | 5096 |
| 7 | 1 | 71.5 | 93.0 | 28 / 35 | 5530 |
| 8 | 1 | 69.4 | 86.0 | 26 / 35 | 5083 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 60 | 93% |
| voidious.micro.BlitzBat 1.05 | 44 | 98% |
| jdw.Hurricane 1.4 | 39 | 90% |
| ds.Oo 2.2 | 16 | 88% |
| gre.svman4.Morfeas 1.4.1 | 15 | 80% |
| adt.Ar2 1.1 | 14 | 86% |
| awesomeness.Elite 1.0 | 10 | 80% |
| amk.ChumbaMini 0.2 | 6 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 612. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 18 | 20% | 46 |
| voidious.mini.BrokenSword 2.0.3 | 16 | 18% | 66 |
| jdw.Hurricane 1.4 | 11 | 12% | 48 |
| gre.svman4.Morfeas 1.4.1 | 11 | 12% | 23 |
| awesomeness.Elite 1.0 | 11 | 12% | 22 |
| adt.Ar2 1.1 | 11 | 12% | 19 |
| ds.Oo 2.2 | 9 | 10% | 35 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 12 |
| amk.ChumbaMini 0.2 | 2 | 2% | 9 |

Posture (Hadur's M records, 266 rounds): 163775 melee ticks, 36708 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56042 sent, 49942 reached their opponent, 8867 virtual hits (17.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 94.9 | 225 / 280 | 1.46 | 23.1% | 63640 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.1% | 225 |
| ak.Fermat 2.0 | 2.0 | 14.6% | 30 |
| shu.nitro.LENIN .T34 | 3.5 | 12.4% | 12 |
| lrem.Spectre 0.4.4 | 3.6 | 12.1% | 10 |
| js.PinBall 1.6 | 5.0 | 10.6% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.0% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 6.9% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 95.2 | 28 / 35 | 8060 |
| 2 | 1 | 74.7 | 96.8 | 30 / 35 | 7852 |
| 3 | 1 | 74.9 | 96.8 | 28 / 35 | 8415 |
| 4 | 1 | 74.0 | 93.3 | 28 / 35 | 7931 |
| 5 | 1 | 74.6 | 94.9 | 31 / 35 | 7956 |
| 6 | 1 | 74.3 | 93.0 | 28 / 35 | 7986 |
| 7 | 1 | 73.4 | 93.7 | 24 / 35 | 7684 |
| 8 | 1 | 74.6 | 95.2 | 28 / 35 | 7756 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 104 | 87% |
| shu.nitro.LENIN .T34 | 65 | 95% |
| lrem.Spectre 0.4.4 | 48 | 92% |
| js.PinBall 1.6 | 17 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 6 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 25 | 45% | 92 |
| shu.nitro.LENIN .T34 | 14 | 25% | 98 |
| lrem.Spectre 0.4.4 | 8 | 15% | 39 |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 5% | 10 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 5% | 9 |
| js.PinBall 1.6 | 2 | 4% | 28 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 201589 melee ticks, 65949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61487 sent, 55274 reached their opponent, 13635 virtual hits (24.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 87.4 | 217 / 280 | 2.13 | 20.6% | 49067 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.6% | 217 |
| mk.Alpha 0.2.1 | 2.0 | 13.9% | 40 |
| EH.Eagle 1.0.6 | 3.3 | 10.9% | 8 |
| techdude.kombat.FlamingKombat 1.5 | 5.1 | 9.4% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 5.4 | 9.2% | 5 |
| joe.ADinosaur 1.0 | 6.6 | 8.5% | 1 |
| throxbot.ThroxBot 0.1 | 6.8 | 7.9% | 3 |
| wee.Gem 1.8.4 | 6.8 | 8.2% | 5 |
| caimano.Furia_Ceca 0.22 | 8.4 | 6.7% | 0 |
| cs.Grudge 1.0 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 71.7 | 19 / 35 | 6278 |
| 2 | 1 | 72.9 | 96.8 | 32 / 35 | 6459 |
| 3 | 1 | 70.8 | 92.1 | 30 / 35 | 5448 |
| 4 | 1 | 71.5 | 93.3 | 28 / 35 | 6050 |
| 5 | 1 | 65.3 | 66.3 | 18 / 35 | 5985 |
| 6 | 1 | 72.0 | 93.7 | 31 / 35 | 6295 |
| 7 | 1 | 72.5 | 94.3 | 30 / 35 | 6403 |
| 8 | 1 | 71.5 | 91.1 | 29 / 35 | 6149 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 132 | 94% |
| EH.Eagle 1.0.6 | 41 | 95% |
| techdude.kombat.FlamingKombat 1.5 | 17 | 100% |
| throxbot.ThroxBot 0.1 | 16 | 94% |
| sheldor.melee.nano.TestMelee 0.1 | 9 | 100% |
| joe.ADinosaur 1.0 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |
| wee.Gem 1.8.4 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 476. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 21 | 33% | 117 |
| cs.Grudge 1.0 | 18 | 29% | 21 |
| EH.Eagle 1.0.6 | 7 | 11% | 46 |
| throxbot.ThroxBot 0.1 | 5 | 8% | 23 |
| caimano.Furia_Ceca 0.22 | 5 | 8% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 5% | 23 |
| wee.Gem 1.8.4 | 2 | 3% | 11 |
| sheldor.melee.nano.TestMelee 0.1 | 1 | 2% | 15 |
| joe.ADinosaur 1.0 | 1 | 2% | 9 |

Posture (Hadur's M records, 267 rounds): 155235 melee ticks, 47289 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 57 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 49986 sent, 43865 reached their opponent, 10330 virtual hits (23.5% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 91.3 | 203 / 280 | 1.78 | 20.0% | 40500 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.0% | 203 |
| kid.test.NightFox .2 | 2.0 | 14.9% | 39 |
| uji.Antique 1.0 | 3.3 | 11.4% | 21 |
| pfvicm.Sobieski 7.2.3b | 4.1 | 10.4% | 7 |
| qohnil.blot.BlotBot 3.61 | 5.0 | 9.8% | 4 |
| amk.ChumbaWumba 0.3 | 6.1 | 8.3% | 1 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.4% | 2 |
| matt.advanced.Katana 1.0 | 8.5 | 6.0% | 3 |
| stelo.Lifestealer 1.0 | 9.3 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.9 | 24 / 35 | 4963 |
| 2 | 1 | 69.1 | 90.5 | 22 / 35 | 4828 |
| 3 | 1 | 69.0 | 86.3 | 25 / 35 | 4870 |
| 4 | 1 | 71.3 | 95.6 | 28 / 35 | 5389 |
| 5 | 1 | 69.7 | 91.4 | 25 / 35 | 4943 |
| 6 | 1 | 69.9 | 91.4 | 25 / 35 | 4738 |
| 7 | 1 | 70.4 | 91.4 | 25 / 35 | 5328 |
| 8 | 1 | 71.5 | 95.2 | 29 / 35 | 5441 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 119 | 88% |
| uji.Antique 1.0 | 58 | 81% |
| qohnil.blot.BlotBot 3.61 | 14 | 93% |
| amk.ChumbaWumba 0.3 | 12 | 100% |
| ahr.ice.Ice 1.0.2 | 11 | 100% |
| pfvicm.Sobieski 7.2.3b | 10 | 90% |
| stelo.PianistNano 1.2 | 3 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 692. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 19 | 24% | 80 |
| uji.Antique 1.0 | 18 | 23% | 62 |
| pfvicm.Sobieski 7.2.3b | 18 | 23% | 33 |
| amk.ChumbaWumba 0.3 | 7 | 9% | 24 |
| ahr.ice.Ice 1.0.2 | 4 | 5% | 28 |
| qohnil.blot.BlotBot 3.61 | 4 | 5% | 24 |
| stelo.Lifestealer 1.0 | 4 | 5% | 11 |
| stelo.PianistNano 1.2 | 3 | 4% | 6 |
| matt.advanced.Katana 1.0 | 1 | 1% | 10 |

Posture (Hadur's M records, 264 rounds): 163195 melee ticks, 46650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52777 sent, 46761 reached their opponent, 7556 virtual hits (16.2% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.2 | 198 / 280 | 1.70 | 21.4% | 47910 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.4% | 198 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 15.0% | 48 |
| deewiant.Anomaly 0.2 | 2.6 | 14.3% | 28 |
| myl.micro.Troodon 1.10 | 4.3 | 11.0% | 2 |
| jok.PheonixM 0.1.2 | 4.8 | 10.2% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.6% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.4% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.0% | 0 |
| ap.Frederick 1.1 | 8.9 | 4.4% | 0 |
| jangs.ns51 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.8 | 21 / 35 | 5657 |
| 2 | 1 | 71.4 | 88.9 | 22 / 35 | 5791 |
| 3 | 1 | 72.0 | 93.0 | 24 / 35 | 6000 |
| 4 | 1 | 71.6 | 89.5 | 22 / 35 | 5919 |
| 5 | 1 | 72.2 | 93.0 | 26 / 35 | 5742 |
| 6 | 1 | 73.2 | 93.7 | 27 / 35 | 6399 |
| 7 | 1 | 73.7 | 96.2 | 30 / 35 | 6237 |
| 8 | 1 | 72.7 | 93.7 | 26 / 35 | 6165 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 89 | 81% |
| deewiant.Anomaly 0.2 | 78 | 83% |
| myl.micro.Troodon 1.10 | 30 | 100% |
| jok.PheonixM 0.1.2 | 20 | 90% |
| ph.melee.ArcherME 0.3 | 5 | 100% |
| ap.Frederick 1.1 | 3 | 100% |
| jangs.ns51 1.0 | 2 | 100% |
| DBall.Anarchy 0.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 30 | 35% | 104 |
| deewiant.Anomaly 0.2 | 28 | 33% | 99 |
| jok.PheonixM 0.1.2 | 9 | 11% | 22 |
| myl.micro.Troodon 1.10 | 7 | 8% | 30 |
| ph.melee.ArcherME 0.3 | 6 | 7% | 13 |
| fullsail.TimbotNoPrediction 1.0 | 3 | 4% | 7 |
| DBall.Anarchy 0.1 | 1 | 1% | 3 |
| jangs.ns51 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 208827 melee ticks, 104802 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65069 sent, 59112 reached their opponent, 9449 virtual hits (16.0% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 8 battles (27.9 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.9 | 152 / 280 | 1.97 | 21.5% | 44455 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.5% | 152 |
| darkcanuck.B26354 1.06 | 2.6 | 15.1% | 56 |
| oog.melee.Capulet 1.2 | 2.8 | 14.5% | 33 |
| stelo.PastFuture 2.3.2 | 3.6 | 13.4% | 21 |
| intruder.PrairieWolf 2.61 | 5.4 | 9.6% | 5 |
| tripphippy.Alice 1.1 | 6.1 | 8.4% | 10 |
| ntc.Opposite 1.5 | 7.0 | 7.5% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 6.8% | 2 |
| GarmBox.Anger 1.0 | 9.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.4 | 21 / 35 | 5728 |
| 2 | 1 | 68.5 | 84.6 | 18 / 35 | 5202 |
| 3 | 1 | 68.3 | 85.0 | 16 / 35 | 5198 |
| 4 | 1 | 68.5 | 85.7 | 18 / 35 | 5328 |
| 5 | 1 | 69.6 | 86.8 | 17 / 35 | 5573 |
| 6 | 1 | 70.3 | 89.3 | 19 / 35 | 5551 |
| 7 | 1 | 70.1 | 87.9 | 20 / 35 | 5799 |
| 8 | 1 | 71.9 | 92.5 | 23 / 35 | 6076 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 79 | 67% |
| oog.melee.Capulet 1.2 | 64 | 73% |
| stelo.PastFuture 2.3.2 | 26 | 73% |
| intruder.PrairieWolf 2.61 | 22 | 95% |
| tripphippy.Alice 1.1 | 9 | 67% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 100% |
| ntc.Opposite 1.5 | 2 | 50% |

Hadur died in 129 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 49 | 38% | 102 |
| oog.melee.Capulet 1.2 | 40 | 31% | 83 |
| stelo.PastFuture 2.3.2 | 13 | 10% | 40 |
| tripphippy.Alice 1.1 | 13 | 10% | 19 |
| intruder.PrairieWolf 2.61 | 5 | 4% | 21 |
| fowl3628800.LightningBolt 2.6.0 | 4 | 3% | 8 |
| ntc.Opposite 1.5 | 4 | 3% | 5 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 211561 melee ticks, 70510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 90 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58397 sent, 52882 reached their opponent, 9686 virtual hits (18.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 222 over 8 battles (27.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 83.0 | 118 / 280 | 2.53 | 17.8% | 38798 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.4 | 18.0% | 110 |
| hadur117.Hadur 3.27.1bb | 1.6 | 17.8% | 118 |
| gh.mini.Griezel 0.2 | 3.0 | 13.3% | 41 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.1% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.1% | 5 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.1% | 1 |
| timmit.nano.TimDog 0.33 | 6.9 | 6.9% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.3% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.8% | 0 |
| fm.mammillarias 1.3 | 9.1 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 87.3 | 15 / 35 | 5176 |
| 2 | 2 | 67.9 | 84.4 | 14 / 35 | 4760 |
| 3 | 2 | 67.3 | 82.9 | 14 / 35 | 4737 |
| 4 | 2 | 66.2 | 80.3 | 13 / 35 | 4377 |
| 5 | 2 | 66.1 | 79.4 | 13 / 35 | 4704 |
| 6 | 2 | 68.2 | 83.8 | 15 / 35 | 5025 |
| 7 | 1 | 68.1 | 82.2 | 19 / 35 | 5256 |
| 8 | 1 | 68.0 | 83.5 | 15 / 35 | 4763 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 88 | 64% |
| gh.mini.Griezel 0.2 | 57 | 74% |
| d414.nano.Quantum 1.0.0 | 12 | 83% |
| spinnercat.micro.Tyger 0.1 | 5 | 100% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 846. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 73 | 45% | 127 |
| gh.mini.Griezel 0.2 | 39 | 24% | 76 |
| d414.nano.Quantum 1.0.0 | 17 | 10% | 25 |
| spinnercat.micro.Tyger 0.1 | 16 | 10% | 23 |
| timmit.nano.TimDog 0.33 | 7 | 4% | 11 |
| gh.nano.Grofvuil 0.2 | 3 | 2% | 11 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 3 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 203424 melee ticks, 58770 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 56 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61789 sent, 55572 reached their opponent, 9282 virtual hits (16.7% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.8 | 213 / 280 | 1.65 | 20.5% | 45165 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.5% | 213 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.2% | 39 |
| lxx.ConceptA 0.8 | 3.4 | 11.2% | 7 |
| apc.botM 3.0 | 3.8 | 11.1% | 10 |
| vjik.UnViolation 1.1 | 5.1 | 9.6% | 5 |
| bayen.UbaMicro 1.4 | 6.5 | 8.2% | 2 |
| panzer.Panzer 0.2 | 7.8 | 6.8% | 0 |
| conscience.Electron 1.3g | 7.8 | 6.6% | 0 |
| yk.JahMicro 1.0 | 7.9 | 6.5% | 3 |
| donjezza.Jezza 1.0 | 9.9 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 94.6 | 26 / 35 | 5472 |
| 2 | 1 | 70.2 | 93.0 | 25 / 35 | 5496 |
| 3 | 1 | 68.7 | 86.0 | 24 / 35 | 5335 |
| 4 | 1 | 70.7 | 91.7 | 28 / 35 | 5767 |
| 5 | 1 | 70.3 | 91.4 | 28 / 35 | 5595 |
| 6 | 1 | 71.4 | 94.6 | 29 / 35 | 5984 |
| 7 | 1 | 70.1 | 93.3 | 22 / 35 | 5596 |
| 8 | 1 | 71.9 | 97.5 | 31 / 35 | 5920 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 126 | 83% |
| apc.botM 3.0 | 37 | 86% |
| lxx.ConceptA 0.8 | 25 | 88% |
| vjik.UnViolation 1.1 | 20 | 95% |
| yk.JahMicro 1.0 | 12 | 100% |
| bayen.UbaMicro 1.4 | 9 | 100% |
| panzer.Panzer 0.2 | 7 | 100% |
| donjezza.Jezza 1.0 | 6 | 83% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 723. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 22 | 32% | 122 |
| lxx.ConceptA 0.8 | 16 | 24% | 35 |
| apc.botM 3.0 | 13 | 19% | 44 |
| bayen.UbaMicro 1.4 | 6 | 9% | 18 |
| conscience.Electron 1.3g | 5 | 7% | 9 |
| vjik.UnViolation 1.1 | 2 | 3% | 27 |
| panzer.Panzer 0.2 | 2 | 3% | 6 |
| yk.JahMicro 1.0 | 1 | 1% | 13 |
| donjezza.Jezza 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 264 rounds): 158801 melee ticks, 67721 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51602 sent, 45461 reached their opponent, 8950 virtual hits (19.7% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.8 | 195 / 280 | 1.74 | 21.1% | 47552 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.1% | 195 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 37 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.4 | 12.3% | 15 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 11.3% | 15 |
| labg.Cataclysm 2.05 | 4.6 | 10.7% | 14 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.0% | 4 |
| baal.nano.N 1.42 | 6.4 | 8.3% | 0 |
| sanja.First 0.1 | 8.4 | 4.9% | 0 |
| zyx.micro.Ant 1.1 | 8.8 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.9 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 87.6 | 21 / 35 | 5509 |
| 2 | 1 | 71.4 | 90.8 | 22 / 35 | 5793 |
| 3 | 1 | 73.5 | 95.6 | 30 / 35 | 6223 |
| 4 | 1 | 69.7 | 86.3 | 18 / 35 | 5489 |
| 5 | 1 | 72.5 | 92.1 | 27 / 35 | 6228 |
| 6 | 1 | 72.9 | 95.2 | 27 / 35 | 6263 |
| 7 | 1 | 71.6 | 91.1 | 25 / 35 | 6093 |
| 8 | 1 | 72.7 | 95.9 | 25 / 35 | 5954 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 101 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 54 | 87% |
| gre.svman4.Leonidas 1.3.2 | 38 | 89% |
| labg.Cataclysm 2.05 | 14 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 70% |
| baal.nano.N 1.42 | 4 | 100% |
| zyx.micro.Ant 1.1 | 3 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 970. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 36 | 42% | 116 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 15 | 18% | 64 |
| gre.svman4.Leonidas 1.3.2 | 14 | 16% | 33 |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 13% | 18 |
| labg.Cataclysm 2.05 | 6 | 7% | 31 |
| baal.nano.N 1.42 | 1 | 1% | 11 |
| zyx.micro.Ant 1.1 | 1 | 1% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
| sanja.First 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 223217 melee ticks, 75210 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68547 sent, 62313 reached their opponent, 9759 virtual hits (15.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 92.4 | 184 / 280 | 1.68 | 21.1% | 52563 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.1% | 184 |
| kid.Gladiator .7.2 | 2.0 | 16.4% | 47 |
| stelo.Spread 0.9 | 3.0 | 14.7% | 28 |
| jcs.Seth 1.8 | 4.1 | 11.4% | 16 |
| tcf.Reach 3 | 4.9 | 10.0% | 8 |
| cli.Dancer 1.1 | 6.0 | 9.2% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.7% | 0 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.9% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 87.0 | 18 / 35 | 6176 |
| 2 | 1 | 73.4 | 94.9 | 25 / 35 | 6909 |
| 3 | 1 | 72.0 | 91.7 | 20 / 35 | 6437 |
| 4 | 1 | 73.0 | 95.6 | 24 / 35 | 6523 |
| 5 | 1 | 73.3 | 94.9 | 23 / 35 | 7067 |
| 6 | 1 | 72.8 | 93.7 | 28 / 35 | 6688 |
| 7 | 1 | 71.0 | 89.8 | 21 / 35 | 5960 |
| 8 | 1 | 72.7 | 91.7 | 25 / 35 | 6803 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 114 | 75% |
| stelo.Spread 0.9 | 75 | 80% |
| jcs.Seth 1.8 | 36 | 81% |
| tcf.Reach 3 | 6 | 100% |
| ratosh.Wesco 1.4 | 2 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 1094. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 45 | 46% | 112 |
| stelo.Spread 0.9 | 23 | 23% | 87 |
| jcs.Seth 1.8 | 14 | 14% | 46 |
| tcf.Reach 3 | 8 | 8% | 15 |
| ratosh.Wesco 1.4 | 3 | 3% | 5 |
| cli.Dancer 1.1 | 2 | 2% | 10 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 2 |
| sample.VelociRobot 1.0 | 0 | 0% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 217575 melee ticks, 125374 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64456 sent, 58298 reached their opponent, 9990 virtual hits (17.1% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.3 | 111 / 280 | 2.32 | 17.8% | 37789 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.5% | 142 |
| hadur117.Hadur 3.27.1bb | 1.8 | 17.8% | 111 |
| gh.mini.Gruwel 0.9 | 3.3 | 13.1% | 17 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.4% | 8 |
| rz.HawkOnFire 0.1 | 4.6 | 11.1% | 3 |
| wit.Chuliath 1.0 | 6.3 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.4 | 5.5% | 0 |
| dans.Cinnamon 1.2 | 8.5 | 5.2% | 0 |
| stelo.MyAgileRobot 0.2 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 84.1 | 9 / 35 | 4616 |
| 2 | 1 | 68.7 | 87.9 | 16 / 35 | 4849 |
| 3 | 2 | 68.8 | 89.2 | 14 / 35 | 4843 |
| 4 | 2 | 65.2 | 78.4 | 11 / 35 | 4288 |
| 5 | 2 | 68.3 | 85.1 | 17 / 35 | 4844 |
| 6 | 1 | 68.5 | 88.3 | 17 / 35 | 4668 |
| 7 | 2 | 66.9 | 83.8 | 12 / 35 | 4619 |
| 8 | 2 | 68.2 | 85.7 | 15 / 35 | 5062 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 133 | 47% |
| gh.mini.Gruwel 0.9 | 36 | 75% |
| dmh.robocode.robot.BlackDeath 9.2 | 14 | 71% |
| rz.HawkOnFire 0.1 | 10 | 80% |
| wit.Chuliath 1.0 | 2 | 100% |
| dans.Cinnamon 1.2 | 1 | 100% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |

Hadur died in 170 of 280 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 95 | 56% | 157 |
| gh.mini.Gruwel 0.9 | 25 | 15% | 51 |
| dmh.robocode.robot.BlackDeath 9.2 | 21 | 12% | 31 |
| rz.HawkOnFire 0.1 | 14 | 8% | 22 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 9 | 5% | 10 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| wit.Chuliath 1.0 | 1 | 1% | 3 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 181338 melee ticks, 142793 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 110 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 110 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54419 sent, 48071 reached their opponent, 7744 virtual hits (16.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 96.8 | 246 / 280 | 1.29 | 23.6% | 58620 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.6% | 246 |
| alpha.RainingFire 1.0 | 2.4 | 12.6% | 13 |
| bzdp.Pansy 2.1 | 3.5 | 11.6% | 2 |
| bvh.micro.Freya 0.3 | 3.9 | 11.2% | 8 |
| mz.Cork 0.1 | 4.8 | 10.5% | 6 |
| m3thos.Eva02 0.7.1 | 6.1 | 9.6% | 4 |
| bvh.mini.Fenrir 0.39 | 6.4 | 9.2% | 1 |
| dl.BetterWalls 1.0 | 8.0 | 4.7% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.5 | 3.5% | 0 |
| sample.MyFirstRobot 1.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.8 | 32 / 35 | 7250 |
| 2 | 1 | 75.3 | 98.1 | 32 / 35 | 7905 |
| 3 | 1 | 74.6 | 96.8 | 31 / 35 | 7366 |
| 4 | 1 | 74.1 | 96.5 | 31 / 35 | 6870 |
| 5 | 1 | 74.4 | 98.1 | 31 / 35 | 7058 |
| 6 | 1 | 74.3 | 95.9 | 30 / 35 | 7481 |
| 7 | 1 | 74.4 | 96.8 | 30 / 35 | 7299 |
| 8 | 1 | 74.2 | 94.3 | 29 / 35 | 7391 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 65 | 92% |
| alpha.RainingFire 1.0 | 62 | 92% |
| bzdp.Pansy 2.1 | 46 | 100% |
| mz.Cork 0.1 | 44 | 98% |
| bvh.mini.Fenrir 0.39 | 21 | 100% |
| m3thos.Eva02 0.7.1 | 19 | 95% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 34 of 280 rounds, at a mean tick of 859. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 10 | 29% | 62 |
| bvh.micro.Freya 0.3 | 8 | 24% | 54 |
| bzdp.Pansy 2.1 | 5 | 15% | 53 |
| mz.Cork 0.1 | 4 | 12% | 46 |
| bvh.mini.Fenrir 0.39 | 4 | 12% | 17 |
| m3thos.Eva02 0.7.1 | 3 | 9% | 37 |
| dl.BetterWalls 1.0 | 0 | 0% | 6 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 190798 melee ticks, 55982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60579 sent, 54733 reached their opponent, 11892 virtual hits (21.7% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 8 battles (47.3 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 92.3 | 230 / 280 | 1.69 | 20.6% | 50471 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.6% | 230 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.9 | 10.8% | 9 |
| germ.TheMind .2 | 3.6 | 10.1% | 5 |
| mn.nano.perceptual.Impact 1.3.0 | 5.3 | 8.9% | 3 |
| EBBU.Sim2 1.02 | 5.3 | 9.2% | 4 |
| agrach.Dalek 1.0 | 6.0 | 8.7% | 9 |
| stelo.UntouchableNano 1.3 | 6.5 | 8.6% | 9 |
| lmk.ACPFinal 0.1 | 6.8 | 8.5% | 4 |
| mb.Beast 0.1 | 8.1 | 7.8% | 6 |
| skm.Ryubot 1.0 | 9.6 | 6.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.8 | 27 / 35 | 6308 |
| 2 | 1 | 69.5 | 90.2 | 28 / 35 | 6075 |
| 3 | 1 | 69.8 | 91.1 | 28 / 35 | 6265 |
| 4 | 1 | 69.8 | 90.2 | 27 / 35 | 6492 |
| 5 | 1 | 71.3 | 97.1 | 31 / 35 | 6374 |
| 6 | 1 | 69.7 | 90.8 | 27 / 35 | 6295 |
| 7 | 1 | 70.7 | 92.7 | 31 / 35 | 6424 |
| 8 | 1 | 70.7 | 95.6 | 31 / 35 | 6238 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 43 | 98% |
| stelo.UntouchableNano 1.3 | 41 | 93% |
| agrach.Dalek 1.0 | 37 | 95% |
| lmk.ACPFinal 0.1 | 36 | 97% |
| com.syncleus.robocode.Dreadnaught 0.1 | 26 | 92% |
| mb.Beast 0.1 | 22 | 86% |
| EBBU.Sim2 1.02 | 20 | 100% |
| skm.Ryubot 1.0 | 11 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 7 | 86% |

Hadur died in 50 of 280 rounds, at a mean tick of 408. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 12 | 24% | 26 |
| com.syncleus.robocode.Dreadnaught 0.1 | 8 | 16% | 51 |
| agrach.Dalek 1.0 | 7 | 14% | 45 |
| stelo.UntouchableNano 1.3 | 7 | 14% | 30 |
| mb.Beast 0.1 | 6 | 12% | 37 |
| lmk.ACPFinal 0.1 | 4 | 8% | 40 |
| germ.TheMind .2 | 4 | 8% | 22 |
| EBBU.Sim2 1.02 | 2 | 4% | 19 |
| skm.Ryubot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 123772 melee ticks, 25893 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 40294 sent, 34327 reached their opponent, 9971 virtual hits (29.0% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 92.7 | 205 / 280 | 1.66 | 21.1% | 49515 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.1% | 205 |
| justin.Mallais 14.0 | 2.1 | 14.7% | 39 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 12 |
| bts.mega.Gnarly 1.4 | 4.1 | 11.2% | 17 |
| cs.Wren 1.0 | 4.9 | 10.2% | 1 |
| kdf.KoulDestroyer 1.0 | 5.9 | 9.0% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.3 | 6.9% | 4 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.9 | 6.2% | 0 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.3% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.7 | 24 / 35 | 6221 |
| 2 | 1 | 73.4 | 97.5 | 30 / 35 | 6788 |
| 3 | 1 | 71.5 | 90.5 | 26 / 35 | 6099 |
| 4 | 1 | 71.5 | 92.7 | 25 / 35 | 6084 |
| 5 | 1 | 71.6 | 91.7 | 24 / 35 | 6447 |
| 6 | 1 | 71.3 | 92.4 | 24 / 35 | 5973 |
| 7 | 1 | 70.5 | 90.5 | 24 / 35 | 5764 |
| 8 | 1 | 72.0 | 93.3 | 28 / 35 | 6139 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 111 | 86% |
| bvh.mini.Freya 0.55 | 44 | 91% |
| bts.mega.Gnarly 1.4 | 42 | 76% |
| cs.Wren 1.0 | 16 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 12 | 92% |
| kdf.KoulDestroyer 1.0 | 12 | 83% |

Hadur died in 77 of 280 rounds, at a mean tick of 755. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 27 | 35% | 115 |
| bts.mega.Gnarly 1.4 | 14 | 18% | 52 |
| bvh.mini.Freya 0.55 | 11 | 14% | 47 |
| cs.Wren 1.0 | 10 | 13% | 26 |
| kdf.KoulDestroyer 1.0 | 10 | 13% | 15 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 5% | 16 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 177373 melee ticks, 66191 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55610 sent, 49190 reached their opponent, 10843 virtual hits (22.0% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.9 | 238 / 280 | 1.33 | 25.0% | 55786 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 25.0% | 238 |
| bvh.fry.Freya 0.82 | 2.0 | 15.8% | 11 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 25 |
| winamp32.micro.MicroMacro 1.0 | 4.1 | 9.9% | 2 |
| gimp.GimpBot 0.1 | 4.9 | 9.1% | 2 |
| apollokidd.ApolloKidd 0.9 | 6.4 | 7.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.0% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.5% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 9.0 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 97.1 | 30 / 35 | 7678 |
| 2 | 1 | 74.4 | 97.1 | 31 / 35 | 7192 |
| 3 | 1 | 72.2 | 92.9 | 27 / 35 | 6532 |
| 4 | 1 | 73.3 | 97.1 | 30 / 35 | 6738 |
| 5 | 1 | 73.5 | 95.0 | 29 / 35 | 7141 |
| 6 | 1 | 73.2 | 96.8 | 31 / 35 | 6658 |
| 7 | 1 | 72.2 | 92.5 | 27 / 35 | 6760 |
| 8 | 1 | 74.0 | 98.9 | 33 / 35 | 7087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 130 | 94% |
| az.Ololobot 0.2.4 | 103 | 87% |
| winamp32.micro.MicroMacro 1.0 | 16 | 100% |
| gimp.GimpBot 0.1 | 5 | 80% |
| stelo.SoRobotNanoMelee 1.2 | 3 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 19 | 43% | 132 |
| bvh.fry.Freya 0.82 | 15 | 34% | 93 |
| gimp.GimpBot 0.1 | 4 | 9% | 17 |
| winamp32.micro.MicroMacro 1.0 | 3 | 7% | 22 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 5% | 4 |
| apollokidd.ApolloKidd 0.9 | 1 | 2% | 7 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 189317 melee ticks, 114198 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54461 sent, 49139 reached their opponent, 9794 virtual hits (19.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.3 | 218 / 280 | 1.60 | 22.0% | 52291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.0% | 218 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.1% | 29 |
| kano.gamma.KanoGamma 1.8 | 3.3 | 12.3% | 13 |
| mz.AntiGrav 1.0 | 4.1 | 10.9% | 11 |
| Polkwane.SmashMelee 1.0 | 4.6 | 10.4% | 6 |
| stelo.Randomness 1.0 | 6.4 | 8.8% | 2 |
| alpha.BlackIce 1.0 | 6.6 | 8.6% | 1 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.8% | 0 |
| sample.Corners 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 95.9 | 30 / 35 | 6557 |
| 2 | 1 | 72.8 | 94.9 | 25 / 35 | 6295 |
| 3 | 1 | 72.5 | 92.4 | 27 / 35 | 6469 |
| 4 | 1 | 73.0 | 91.4 | 28 / 35 | 6833 |
| 5 | 1 | 71.7 | 90.5 | 25 / 35 | 6367 |
| 6 | 1 | 73.3 | 93.7 | 28 / 35 | 6694 |
| 7 | 1 | 73.3 | 94.9 | 29 / 35 | 6779 |
| 8 | 1 | 72.3 | 92.7 | 26 / 35 | 6297 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 93 | 89% |
| kano.gamma.KanoGamma 1.8 | 61 | 87% |
| mz.AntiGrav 1.0 | 32 | 94% |
| stelo.Randomness 1.0 | 21 | 100% |
| Polkwane.SmashMelee 1.0 | 20 | 95% |
| alpha.BlackIce 1.0 | 10 | 90% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 22 | 35% | 85 |
| kano.gamma.KanoGamma 1.8 | 16 | 26% | 72 |
| stelo.Randomness 1.0 | 7 | 11% | 33 |
| Polkwane.SmashMelee 1.0 | 7 | 11% | 23 |
| alpha.BlackIce 1.0 | 4 | 6% | 19 |
| mz.AntiGrav 1.0 | 3 | 5% | 27 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 12 |
| testantiswapgun.AntiSwap 1.0 | 1 | 2% | 5 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 190185 melee ticks, 62795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 150 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 150 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59702 sent, 53519 reached their opponent, 11647 virtual hits (21.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 8 battles (26.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.4 | 182 / 280 | 1.86 | 20.0% | 43060 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.0% | 182 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 61 |
| ary.Swarm 1.1 | 3.4 | 13.2% | 14 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.4% | 15 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.6% | 7 |
| shrub.Silver v048 | 6.1 | 8.5% | 1 |
| zyx.nano.Ant 1.1 | 6.9 | 7.2% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.4% | 0 |
| jsal.Jsalbot 1.0 | 8.8 | 5.1% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 89.5 | 24 / 35 | 5106 |
| 2 | 1 | 69.3 | 87.0 | 19 / 35 | 5181 |
| 3 | 1 | 71.1 | 90.5 | 23 / 35 | 5636 |
| 4 | 1 | 70.4 | 90.2 | 18 / 35 | 5462 |
| 5 | 1 | 70.9 | 90.8 | 23 / 35 | 5507 |
| 6 | 1 | 71.0 | 92.4 | 25 / 35 | 5278 |
| 7 | 1 | 71.4 | 93.3 | 25 / 35 | 5430 |
| 8 | 1 | 70.9 | 89.8 | 25 / 35 | 5460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 113 | 77% |
| lessonz.robocode.Oz 0.5.0 | 54 | 96% |
| ary.Swarm 1.1 | 32 | 84% |
| simonton.nano.MeleeSeed 1.8 | 11 | 91% |
| shrub.Silver v048 | 3 | 100% |
| stelo.Mirror 1.1 | 2 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 56% | 148 |
| ary.Swarm 1.1 | 18 | 18% | 48 |
| lessonz.robocode.Oz 0.5.0 | 11 | 11% | 43 |
| simonton.nano.MeleeSeed 1.8 | 8 | 8% | 20 |
| shrub.Silver v048 | 3 | 3% | 8 |
| zyx.nano.Ant 1.1 | 2 | 2% | 5 |
| stelo.Mirror 1.1 | 1 | 1% | 4 |
| jsal.Jsalbot 1.0 | 0 | 0% | 2 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 195018 melee ticks, 102113 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60939 sent, 54721 reached their opponent, 8544 virtual hits (15.6% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.2 | 253 / 280 | 1.34 | 23.4% | 61319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.4% | 253 |
| wompi.Wallaby 5.1 | 2.1 | 14.5% | 17 |
| maribo.mini.MiniQuester 0.1 | 2.9 | 13.3% | 4 |
| ara.Shera 0.88 | 4.0 | 11.9% | 4 |
| amz.NanoClone 1.41 | 5.0 | 8.8% | 0 |
| dsw.StaticD 1.0 | 6.5 | 6.8% | 2 |
| maribo.IotaCT 1.1 | 7.1 | 6.1% | 0 |
| mme.NikeEnhanced 2.0 | 8.0 | 5.5% | 0 |
| stelo.MirrorMicro 1.0 | 8.5 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 94.6 | 31 / 35 | 7884 |
| 2 | 1 | 73.4 | 94.9 | 30 / 35 | 7402 |
| 3 | 1 | 74.8 | 98.7 | 32 / 35 | 7739 |
| 4 | 1 | 74.1 | 96.5 | 32 / 35 | 7582 |
| 5 | 1 | 73.9 | 94.9 | 30 / 35 | 7529 |
| 6 | 1 | 74.5 | 97.1 | 34 / 35 | 7721 |
| 7 | 1 | 74.7 | 97.8 | 33 / 35 | 7710 |
| 8 | 1 | 74.1 | 95.2 | 31 / 35 | 7752 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 157 | 97% |
| maribo.mini.MiniQuester 0.1 | 80 | 98% |
| ara.Shera 0.88 | 17 | 88% |
| amz.NanoClone 1.41 | 6 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 27 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 10 | 37% | 141 |
| ara.Shera 0.88 | 7 | 26% | 34 |
| maribo.mini.MiniQuester 0.1 | 5 | 19% | 78 |
| amz.NanoClone 1.41 | 3 | 11% | 8 |
| dsw.StaticD 1.0 | 1 | 4% | 8 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 4% | 3 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 195773 melee ticks, 70352 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60105 sent, 53979 reached their opponent, 12674 virtual hits (23.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 194 over 8 battles (24.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 84.4 | 101 / 280 | 2.40 | 18.1% | 42622 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.7% | 149 |
| hadur117.Hadur 3.27.1bb | 1.9 | 18.1% | 101 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.8% | 23 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.1% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.2% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.3% | 0 |
| mz.NanoGod 2.02 | 7.4 | 7.6% | 2 |
| jab.DiamondStealer 5 | 7.5 | 7.6% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.1 | 81.0 | 11 / 35 | 5208 |
| 2 | 2 | 69.4 | 85.1 | 13 / 35 | 5404 |
| 3 | 2 | 68.5 | 82.2 | 9 / 35 | 5343 |
| 4 | 2 | 69.1 | 84.8 | 10 / 35 | 5287 |
| 5 | 2 | 70.3 | 87.6 | 16 / 35 | 5470 |
| 6 | 1 | 70.1 | 86.3 | 17 / 35 | 5523 |
| 7 | 2 | 69.6 | 85.4 | 15 / 35 | 5262 |
| 8 | 2 | 68.5 | 83.2 | 10 / 35 | 5125 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 129 | 49% |
| brainfade.melee.Dusk 0.44 | 29 | 69% |
| dummy.micro.Sparrow 2.5 | 10 | 100% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 100% |
| Krabb.akim2.Akim2 1.1b | 3 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 179 of 280 rounds, at a mean tick of 1407. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 65% | 177 |
| brainfade.melee.Dusk 0.44 | 25 | 14% | 48 |
| dummy.micro.Sparrow 2.5 | 15 | 8% | 23 |
| wcsv.melee.EngineerMelee 0.1 | 11 | 6% | 15 |
| mz.NanoGod 2.02 | 5 | 3% | 6 |
| Krabb.akim2.Akim2 1.1b | 3 | 2% | 7 |
| jab.DiamondStealer 5 | 3 | 2% | 3 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 201421 melee ticks, 207674 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60081 sent, 53752 reached their opponent, 9469 virtual hits (17.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.8 | 238 / 280 | 1.29 | 23.4% | 59524 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.4% | 238 |
| stelo.Liblix 0.3.1 | 2.3 | 14.9% | 26 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.1% | 13 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.8% | 1 |
| jwirde.Gort 2.0 | 6.1 | 7.3% | 0 |
| stf.PanzerGeneral 0.1 | 6.3 | 7.4% | 1 |
| disan.Chair 2.2.0 | 6.6 | 7.2% | 0 |
| wompi.Quokka 1.6 | 7.3 | 6.6% | 1 |
| sample.Crazy 1.0 | 9.4 | 4.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 96.2 | 29 / 35 | 7671 |
| 2 | 1 | 74.1 | 95.9 | 32 / 35 | 7542 |
| 3 | 1 | 74.5 | 97.8 | 30 / 35 | 7278 |
| 4 | 1 | 74.7 | 98.7 | 32 / 35 | 7687 |
| 5 | 1 | 75.0 | 99.4 | 33 / 35 | 7627 |
| 6 | 1 | 73.5 | 94.6 | 26 / 35 | 7416 |
| 7 | 1 | 73.0 | 94.6 | 26 / 35 | 6954 |
| 8 | 1 | 74.4 | 97.5 | 30 / 35 | 7349 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 123 | 89% |
| tzu.TheArtOfWar 1.2 | 99 | 94% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 21 | 95% |
| disan.Chair 2.2.0 | 6 | 100% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| wompi.Quokka 1.6 | 2 | 50% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 960. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 26 | 62% | 149 |
| tzu.TheArtOfWar 1.2 | 10 | 24% | 82 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 7% | 20 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 9 |
| jwirde.Gort 2.0 | 1 | 2% | 9 |
| wompi.Quokka 1.6 | 1 | 2% | 3 |
| disan.Chair 2.2.0 | 0 | 0% | 5 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 192346 melee ticks, 67598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62590 sent, 56656 reached their opponent, 12079 virtual hits (21.3% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.7 | 195 / 280 | 1.57 | 22.2% | 54681 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.2% | 195 |
| jje.BagPuss 1.2 | 2.1 | 12.4% | 7 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 11.0% | 64 |
| myl.nano.Graviton 1.10 | 4.5 | 10.1% | 4 |
| sul.Lunar 1.1 | 4.9 | 10.3% | 6 |
| fm.claire 1.7 | 6.5 | 8.6% | 0 |
| hvilela.HVilela 0.9 | 6.8 | 8.6% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 6.8 | 8.3% | 2 |
| wit.Deep7 2.0 | 9.1 | 4.8% | 1 |
| abud.ThirdRobo 1.0 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 93.3 | 22 / 35 | 7146 |
| 2 | 1 | 73.5 | 96.5 | 31 / 35 | 6656 |
| 3 | 1 | 72.8 | 94.3 | 24 / 35 | 6992 |
| 4 | 1 | 72.3 | 90.5 | 22 / 35 | 7181 |
| 5 | 1 | 72.2 | 93.7 | 24 / 35 | 6486 |
| 6 | 1 | 73.4 | 95.6 | 27 / 35 | 7013 |
| 7 | 1 | 71.6 | 91.4 | 20 / 35 | 6561 |
| 8 | 1 | 72.5 | 94.3 | 25 / 35 | 6646 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 89 | 53% |
| jje.BagPuss 1.2 | 65 | 94% |
| myl.nano.Graviton 1.10 | 29 | 97% |
| sul.Lunar 1.1 | 28 | 96% |
| pez.mini.ChironexFleckeri 0.5 | 20 | 95% |
| fm.claire 1.7 | 7 | 100% |
| hvilela.HVilela 0.9 | 6 | 83% |
| wit.Deep7 2.0 | 2 | 50% |

Hadur died in 85 of 280 rounds, at a mean tick of 1570. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 53% | 0 |
| jje.BagPuss 1.2 | 12 | 14% | 97 |
| sul.Lunar 1.1 | 9 | 11% | 63 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 7% | 28 |
| myl.nano.Graviton 1.10 | 5 | 6% | 44 |
| fm.claire 1.7 | 4 | 5% | 16 |
| hvilela.HVilela 0.9 | 3 | 4% | 21 |
| wit.Deep7 2.0 | 1 | 1% | 9 |

Posture (Hadur's M records, 266 rounds): 236925 melee ticks, 116166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71556 sent, 65583 reached their opponent, 11297 virtual hits (17.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 85.6 | 128 / 280 | 2.30 | 18.0% | 40283 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 18.0% | 128 |
| kc.mini.Mirage 0.2 | 2.1 | 16.6% | 68 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 15.5% | 68 |
| cx.Princess 1.0 | 4.8 | 9.8% | 9 |
| mz.MicroSheep 1.0 | 4.8 | 10.1% | 3 |
| sadoner.killer 0.2 | 5.6 | 9.1% | 4 |
| arthord.NanoSatanMelee Beta | 7.3 | 6.8% | 0 |
| jeremyreeder.collective.Prophet 5 | 7.8 | 6.4% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.2 | 21 / 35 | 5277 |
| 2 | 1 | 67.6 | 84.4 | 15 / 35 | 5046 |
| 3 | 1 | 68.7 | 86.3 | 19 / 35 | 5140 |
| 4 | 2 | 65.9 | 82.2 | 11 / 35 | 4349 |
| 5 | 1 | 68.0 | 85.7 | 15 / 35 | 5080 |
| 6 | 1 | 68.1 | 86.0 | 13 / 35 | 5322 |
| 7 | 1 | 69.2 | 87.6 | 20 / 35 | 5163 |
| 8 | 1 | 67.5 | 82.2 | 14 / 35 | 4906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 98 | 81% |
| rsalesc.melee.Medina 0.4.5 | 57 | 56% |
| mz.MicroSheep 1.0 | 7 | 100% |
| cx.Princess 1.0 | 6 | 67% |
| sadoner.killer 0.2 | 5 | 80% |
| arthord.NanoSatanMelee Beta | 2 | 100% |

Hadur died in 152 of 280 rounds, at a mean tick of 900. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 59 | 39% | 129 |
| rsalesc.melee.Medina 0.4.5 | 55 | 36% | 94 |
| cx.Princess 1.0 | 11 | 7% | 16 |
| sadoner.killer 0.2 | 9 | 6% | 16 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 7 |
| mz.MicroSheep 1.0 | 5 | 3% | 10 |
| jeremyreeder.collective.Prophet 5 | 4 | 3% | 4 |
| kurios.DOSexe .9a | 3 | 2% | 4 |

Posture (Hadur's M records, 269 rounds): 200549 melee ticks, 93706 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 44 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 55413 sent, 49075 reached their opponent, 7791 virtual hits (15.9% of those reached).

