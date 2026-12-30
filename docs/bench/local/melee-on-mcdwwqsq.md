# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 571 over 8 battles (71.4 per battle, most in one battle 78). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.4 | 156 / 280 | 1.87 | 19.7% | 49728 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 19.7% | 156 |
| voidious.Diamond 1.8.28 | 2.0 | 18.5% | 107 |
| sgp.JollyNinja 3.53 | 3.5 | 11.1% | 13 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.9% | 0 |
| mz.MicroGodMelee 1 | 5.0 | 10.0% | 6 |
| lorneswork.Predator 1.0 | 5.6 | 9.4% | 0 |
| adt.Ar2 1.0 | 6.9 | 7.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.7% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 92.1 | 17 / 35 | 6258 |
| 2 | 1 | 70.2 | 89.8 | 21 / 35 | 5993 |
| 3 | 1 | 71.8 | 93.7 | 20 / 35 | 6788 |
| 4 | 1 | 70.5 | 91.4 | 20 / 35 | 6100 |
| 5 | 1 | 70.1 | 87.6 | 19 / 35 | 6370 |
| 6 | 1 | 70.2 | 88.6 | 20 / 35 | 6301 |
| 7 | 1 | 70.8 | 92.1 | 19 / 35 | 6227 |
| 8 | 1 | 69.5 | 87.6 | 20 / 35 | 5691 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 175 | 63% |
| sgp.JollyNinja 3.53 | 24 | 79% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 100% |
| mz.MicroGodMelee 1 | 9 | 78% |
| lorneswork.Predator 1.0 | 8 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 126 of 280 rounds, at a mean tick of 1328. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 83 | 66% | 198 |
| sgp.JollyNinja 3.53 | 18 | 14% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 11 | 9% | 19 |
| lorneswork.Predator 1.0 | 8 | 6% | 15 |
| mz.MicroGodMelee 1 | 2 | 2% | 13 |
| skm.butterfly 1.0 | 1 | 1% | 1 |
| adt.Ar2 1.0 | 1 | 1% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 181479 melee ticks, 313516 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55095 sent, 48963 reached their opponent, 9978 virtual hits (20.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 798 over 8 battles (99.8 per battle, most in one battle 135). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.8 | 183 / 280 | 1.92 | 20.7% | 49881 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.7% | 183 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.8% | 52 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.5 | 11.9% | 18 |
| lrem.micro.SpikeSoldier 0.4 | 3.6 | 11.5% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.9% | 12 |
| fnc.bandit.Bandit 5.2.0 | 6.4 | 8.1% | 2 |
| Noran.BitchingElk 0.054 | 7.1 | 7.5% | 5 |
| sch.Simone 0.3d | 7.4 | 7.4% | 5 |
| fullsail.SweetTea 1.1 | 9.5 | 3.5% | 1 |
| stelo.PatternRobot 1.0 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 82.2 | 20 / 35 | 5873 |
| 2 | 1 | 72.6 | 94.0 | 22 / 35 | 6874 |
| 3 | 1 | 69.4 | 86.3 | 19 / 35 | 5876 |
| 4 | 1 | 70.7 | 88.9 | 25 / 35 | 5922 |
| 5 | 1 | 71.3 | 92.1 | 24 / 35 | 5873 |
| 6 | 1 | 72.2 | 92.1 | 26 / 35 | 6335 |
| 7 | 1 | 72.9 | 94.9 | 28 / 35 | 6713 |
| 8 | 1 | 70.5 | 87.9 | 19 / 35 | 6415 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 109 | 76% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 40 | 78% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 85% |
| lrem.micro.SpikeSoldier 0.4 | 20 | 95% |
| Noran.BitchingElk 0.054 | 12 | 83% |
| sch.Simone 0.3d | 9 | 78% |
| fnc.bandit.Bandit 5.2.0 | 8 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 37 | 38% | 93 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 14% | 60 |
| lrem.micro.SpikeSoldier 0.4 | 14 | 14% | 27 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 9% | 37 |
| sch.Simone 0.3d | 8 | 8% | 21 |
| stelo.PatternRobot 1.0 | 7 | 7% | 10 |
| fnc.bandit.Bandit 5.2.0 | 5 | 5% | 12 |
| Noran.BitchingElk 0.054 | 2 | 2% | 15 |
| fullsail.SweetTea 1.1 | 2 | 2% | 4 |

Posture (Hadur's M records, 265 rounds): 211272 melee ticks, 66768 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 119 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 119 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 7.

Targeting waves (265 rounds): 71649 sent, 65670 reached their opponent, 11584 virtual hits (17.6% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 591 over 8 battles (73.9 per battle, most in one battle 96). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.5 | 256 / 280 | 1.31 | 23.3% | 65511 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.3% | 256 |
| radnor.DoctorBob 1.42 | 2.0 | 14.1% | 14 |
| vuen.Cake 2.51 | 3.4 | 12.2% | 6 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.2% | 4 |
| urdos.URDOS 1.3 | 5.5 | 7.8% | 0 |
| adt.Ar1 2.1 | 5.8 | 7.7% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.3 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 98.4 | 32 / 35 | 8584 |
| 2 | 1 | 73.8 | 96.5 | 31 / 35 | 8034 |
| 3 | 1 | 74.6 | 99.4 | 34 / 35 | 8264 |
| 4 | 1 | 74.3 | 97.1 | 33 / 35 | 8121 |
| 5 | 1 | 74.3 | 97.1 | 32 / 35 | 8409 |
| 6 | 1 | 74.3 | 97.5 | 32 / 35 | 8399 |
| 7 | 1 | 73.5 | 95.9 | 32 / 35 | 7939 |
| 8 | 1 | 72.3 | 90.5 | 30 / 35 | 7761 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 109 | 97% |
| radnor.DoctorBob 1.42 | 102 | 97% |
| kawigi.nano.Lib 1.0 | 31 | 100% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| adt.Ar1 2.1 | 6 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 608. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 10 | 42% | 90 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 25% | 7 |
| vuen.Cake 2.51 | 3 | 13% | 105 |
| kawigi.nano.Lib 1.0 | 2 | 8% | 32 |
| urdos.URDOS 1.3 | 2 | 8% | 5 |
| adt.Ar1 2.1 | 1 | 4% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 10 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 265 rounds): 160818 melee ticks, 49123 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 47318 sent, 40993 reached their opponent, 12277 virtual hits (29.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 467 over 8 battles (58.4 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 89.4 | 107 / 280 | 1.95 | 19.7% | 53780 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.1 | 21.2% | 156 |
| hadur117.Hadur 3.27mcdwwqsq | 1.9 | 19.7% | 107 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 9 |
| TNT.TNT 0.99.1 | 4.1 | 10.6% | 7 |
| josago.Jorgito 0.16 | 5.0 | 8.8% | 1 |
| css.Delitioner 0.11 | 6.1 | 7.3% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.8% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.5% | 1 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.1 | 89.2 | 12 / 35 | 6855 |
| 2 | 2 | 69.7 | 86.3 | 5 / 35 | 6816 |
| 3 | 2 | 70.5 | 90.5 | 14 / 35 | 6352 |
| 4 | 1 | 71.8 | 91.4 | 17 / 35 | 6850 |
| 5 | 2 | 71.6 | 91.1 | 16 / 35 | 6653 |
| 6 | 2 | 70.7 | 88.3 | 16 / 35 | 6668 |
| 7 | 2 | 70.6 | 87.9 | 11 / 35 | 6771 |
| 8 | 2 | 71.5 | 90.5 | 16 / 35 | 6815 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 180 | 41% |
| TNT.TNT 0.99.1 | 21 | 76% |
| apc.LeeroyJenkins2 1.0 | 19 | 84% |
| josago.Jorgito 0.16 | 2 | 100% |
| spin.Bugstard 0.012b | 1 | 0% |

Hadur died in 174 of 280 rounds, at a mean tick of 1962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 130 | 75% | 203 |
| apc.LeeroyJenkins2 1.0 | 18 | 10% | 32 |
| TNT.TNT 0.99.1 | 15 | 9% | 34 |
| css.Delitioner 0.11 | 3 | 2% | 4 |
| josago.Jorgito 0.16 | 3 | 2% | 4 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 1 | 1% | 1 |
| spin.Bugstard 0.012b | 1 | 1% | 0 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 246383 melee ticks, 343075 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 86 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 2.

Targeting waves (268 rounds): 72729 sent, 66581 reached their opponent, 10028 virtual hits (15.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 350 over 8 battles (43.8 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.2 | 86 / 280 | 2.51 | 17.5% | 42029 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.4 | 17.5% | 86 |
| cb.fire.Firestarter 2.0f | 1.8 | 17.4% | 121 |
| justin.DemonicRage 3.4 | 2.9 | 16.0% | 51 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 16 |
| axeBots.HataMoto 3.09 | 5.4 | 9.1% | 6 |
| ms.Ares 0.19 | 5.6 | 9.1% | 0 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.9% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 85.7 | 11 / 35 | 5331 |
| 2 | 1 | 67.4 | 83.8 | 11 / 35 | 4889 |
| 3 | 1 | 67.8 | 82.9 | 13 / 35 | 5300 |
| 4 | 2 | 66.6 | 80.3 | 8 / 35 | 5096 |
| 5 | 2 | 67.7 | 84.4 | 9 / 35 | 5231 |
| 6 | 1 | 68.0 | 81.0 | 14 / 35 | 5324 |
| 7 | 1 | 68.6 | 84.4 | 12 / 35 | 5508 |
| 8 | 2 | 67.7 | 83.2 | 8 / 35 | 5350 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 78 | 69% |
| cb.fire.Firestarter 2.0f | 58 | 21% |
| wompi.Numbat 2.1 | 15 | 87% |
| axeBots.HataMoto 3.09 | 5 | 80% |
| ms.Ares 0.19 | 2 | 100% |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 100% |

Hadur died in 194 of 280 rounds, at a mean tick of 1144. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 88 | 45% | 104 |
| justin.DemonicRage 3.4 | 57 | 29% | 104 |
| wompi.Numbat 2.1 | 29 | 15% | 41 |
| axeBots.HataMoto 3.09 | 12 | 6% | 17 |
| ms.Ares 0.19 | 4 | 2% | 9 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |

Posture (Hadur's M records, 270 rounds): 204383 melee ticks, 127091 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 73 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 59824 sent, 53271 reached their opponent, 9221 virtual hits (17.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 452 over 8 battles (56.5 per battle, most in one battle 70). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.7 | 222 / 280 | 1.56 | 22.0% | 53827 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.0% | 222 |
| jekl.StoneGhost 0.7 | 2.5 | 14.1% | 12 |
| origin.SleepSiphon 1.7b | 2.5 | 13.9% | 33 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.9% | 6 |
| mld.Wisdom 1.0 | 4.5 | 10.2% | 2 |
| gg.Wolverine 2.0 | 6.0 | 8.2% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.8% | 3 |
| DBall.NUKE 0.1 | 8.3 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.8 | 5.3% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 93.7 | 27 / 35 | 7022 |
| 2 | 1 | 72.4 | 93.3 | 25 / 35 | 6682 |
| 3 | 1 | 70.7 | 86.7 | 27 / 35 | 6176 |
| 4 | 1 | 72.7 | 93.7 | 28 / 35 | 6481 |
| 5 | 1 | 73.6 | 96.2 | 28 / 35 | 7111 |
| 6 | 1 | 72.8 | 94.6 | 29 / 35 | 6447 |
| 7 | 1 | 73.7 | 95.6 | 30 / 35 | 7102 |
| 8 | 1 | 73.4 | 96.2 | 28 / 35 | 6806 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 95 | 93% |
| jekl.StoneGhost 0.7 | 95 | 96% |
| ers.nano.hawk.HawkLA 3.0m | 18 | 89% |
| gg.Wolverine 2.0 | 14 | 93% |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 89% |
| mld.Wisdom 1.0 | 6 | 83% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 20 | 34% | 103 |
| jekl.StoneGhost 0.7 | 17 | 29% | 91 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 9% | 24 |
| ers.nano.hawk.HawkLA 3.0m | 5 | 9% | 24 |
| mld.Wisdom 1.0 | 5 | 9% | 17 |
| gg.Wolverine 2.0 | 5 | 9% | 14 |
| spinnercat.Omen 1.0 | 1 | 2% | 1 |
| DBall.NUKE 0.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 182950 melee ticks, 67623 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54677 sent, 48523 reached their opponent, 11664 virtual hits (24.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 8 battles (44.8 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 96.3 | 220 / 280 | 1.33 | 23.0% | 63022 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.0% | 220 |
| rsalesc.melee.Monk 0.3.6c | 2.1 | 16.2% | 30 |
| rtk.Tachikoma 1.0 | 2.9 | 15.4% | 22 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.3% | 5 |
| franzor.Lizt 1.3.1 | 5.0 | 10.1% | 4 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.8% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.3 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 97.8 | 31 / 35 | 8172 |
| 2 | 1 | 74.2 | 95.6 | 27 / 35 | 7671 |
| 3 | 1 | 75.2 | 98.1 | 30 / 35 | 7869 |
| 4 | 1 | 75.0 | 96.5 | 27 / 35 | 8128 |
| 5 | 1 | 74.2 | 94.3 | 25 / 35 | 7687 |
| 6 | 1 | 74.3 | 96.2 | 25 / 35 | 7652 |
| 7 | 1 | 75.1 | 96.5 | 26 / 35 | 7930 |
| 8 | 1 | 74.8 | 95.9 | 29 / 35 | 7913 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 129 | 89% |
| rsalesc.melee.Monk 0.3.6c | 73 | 68% |
| oog.melee.CapuletDroid 1.1 | 30 | 97% |
| franzor.Lizt 1.3.1 | 27 | 89% |
| sample.Target 1.0 | 1 | 100% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 1492. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 27 | 45% | 92 |
| rtk.Tachikoma 1.0 | 19 | 32% | 123 |
| oog.melee.CapuletDroid 1.1 | 7 | 12% | 45 |
| franzor.Lizt 1.3.1 | 5 | 8% | 2 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 10 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 5 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 226976 melee ticks, 178926 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 58 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65614 sent, 59616 reached their opponent, 12649 virtual hits (21.2% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 697 over 8 battles (87.1 per battle, most in one battle 97). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.7 | 227 / 280 | 1.56 | 21.6% | 49648 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.6% | 227 |
| shrub.Vapour v159 | 2.4 | 12.6% | 22 |
| tm.Yuugao 1.0 | 2.9 | 12.0% | 13 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.8% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.6% | 7 |
| m3thos.Eva00 1.1 | 6.1 | 8.4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 8.0% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.6% | 0 |
| SHAM.WOW 1.4 | 9.4 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 96.8 | 31 / 35 | 6188 |
| 2 | 1 | 72.3 | 94.9 | 31 / 35 | 6129 |
| 3 | 1 | 72.0 | 93.0 | 30 / 35 | 6145 |
| 4 | 1 | 71.3 | 91.1 | 27 / 35 | 6047 |
| 5 | 1 | 72.1 | 93.3 | 29 / 35 | 6521 |
| 6 | 1 | 70.7 | 93.0 | 21 / 35 | 6135 |
| 7 | 1 | 70.9 | 91.1 | 27 / 35 | 6087 |
| 8 | 1 | 72.8 | 96.5 | 31 / 35 | 6396 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 59 | 86% |
| Krabb.sliNk.Garm 0.9u | 54 | 93% |
| tm.Yuugao 1.0 | 50 | 98% |
| com.spp.robocode.MostlyHarmless 010 | 43 | 95% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 94% |
| m3thos.Eva00 1.1 | 11 | 100% |
| qualidafial.MajorDick 1.0.1 | 7 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 19 | 35% | 69 |
| Krabb.sliNk.Garm 0.9u | 11 | 20% | 50 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 19% | 45 |
| tm.Yuugao 1.0 | 6 | 11% | 65 |
| m3thos.Eva00 1.1 | 3 | 6% | 14 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 4% | 26 |
| zyx.nano.BacillusComma 1.0 | 2 | 4% | 6 |
| SHAM.WOW 1.4 | 1 | 2% | 4 |

Posture (Hadur's M records, 265 rounds): 186698 melee ticks, 61100 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 59032 sent, 52760 reached their opponent, 10206 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 563 over 8 battles (70.4 per battle, most in one battle 87). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 81.6 | 123 / 280 | 2.66 | 17.6% | 38290 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.3 | 17.6% | 123 |
| positive.Portia 1.26e | 1.8 | 17.2% | 103 |
| kc.micro.Figment 1.0 | 3.0 | 13.8% | 23 |
| yagami.Tidus 0.11 | 4.3 | 11.2% | 2 |
| pedersen.Grishnakh 1.0 | 5.4 | 9.8% | 13 |
| mc2.enemy.Original 0.9 | 5.4 | 9.6% | 16 |
| dft.Calliope 5.6 | 7.1 | 7.1% | 1 |
| step.nanoPri 1.0 | 8.3 | 5.4% | 0 |
| rdm.Dueler 0.4x | 9.1 | 4.2% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 82.5 | 16 / 35 | 4570 |
| 2 | 1 | 68.9 | 83.8 | 16 / 35 | 5300 |
| 3 | 1 | 68.4 | 83.2 | 17 / 35 | 4949 |
| 4 | 1 | 69.2 | 87.0 | 20 / 35 | 5092 |
| 5 | 1 | 68.5 | 83.8 | 17 / 35 | 5088 |
| 6 | 1 | 65.9 | 76.8 | 13 / 35 | 4735 |
| 7 | 2 | 65.0 | 77.5 | 11 / 35 | 3912 |
| 8 | 2 | 66.2 | 78.1 | 13 / 35 | 4644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 93 | 67% |
| kc.micro.Figment 1.0 | 32 | 94% |
| mc2.enemy.Original 0.9 | 16 | 69% |
| yagami.Tidus 0.11 | 12 | 100% |
| pedersen.Grishnakh 1.0 | 10 | 60% |
| dft.Calliope 5.6 | 1 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 158 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 54 | 34% | 119 |
| kc.micro.Figment 1.0 | 28 | 18% | 58 |
| mc2.enemy.Original 0.9 | 27 | 17% | 39 |
| yagami.Tidus 0.11 | 18 | 11% | 27 |
| pedersen.Grishnakh 1.0 | 16 | 10% | 19 |
| dft.Calliope 5.6 | 6 | 4% | 6 |
| step.nanoPri 1.0 | 3 | 2% | 5 |
| robar.nano.Assertive_Melee 0.2 | 3 | 2% | 4 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 187900 melee ticks, 67000 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59127 sent, 53291 reached their opponent, 8413 virtual hits (15.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 765 over 8 battles (95.6 per battle, most in one battle 119). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 96.9 | 244 / 280 | 1.28 | 22.3% | 55276 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.3% | 244 |
| DTF.Kludgy 1.2b | 2.4 | 13.7% | 16 |
| ne.Chimera 1.2 | 2.8 | 12.9% | 8 |
| ejb.Polaris 1.0.1 | 3.9 | 11.8% | 7 |
| vStar.RAFzilla 2.15 | 5.5 | 10.2% | 5 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.4% | 2 |
| sam.Samspin 1.0 | 7.6 | 5.5% | 0 |
| kurios.DOSexe .9b | 7.9 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.1 | 4.5% | 0 |
| donjezza.Muncho 1.0 | 9.4 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.5 | 31 / 35 | 7109 |
| 2 | 1 | 71.7 | 93.3 | 29 / 35 | 6345 |
| 3 | 1 | 73.2 | 97.1 | 30 / 35 | 7058 |
| 4 | 1 | 72.4 | 94.9 | 28 / 35 | 6811 |
| 5 | 1 | 73.7 | 99.0 | 33 / 35 | 7094 |
| 6 | 1 | 73.6 | 98.7 | 33 / 35 | 7031 |
| 7 | 1 | 73.1 | 97.1 | 29 / 35 | 6993 |
| 8 | 1 | 73.3 | 98.4 | 31 / 35 | 6835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 101 | 92% |
| ejb.Polaris 1.0.1 | 54 | 100% |
| ne.Chimera 1.2 | 53 | 85% |
| vStar.RAFzilla 2.15 | 26 | 92% |
| tvv.micro.Antares 1.1.1 | 17 | 100% |
| kurios.DOSexe .9b | 6 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 13 | 36% | 85 |
| ne.Chimera 1.2 | 13 | 36% | 52 |
| ejb.Polaris 1.0.1 | 4 | 11% | 67 |
| vStar.RAFzilla 2.15 | 3 | 8% | 28 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 18 |
| kurios.DOSexe .9b | 1 | 3% | 17 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 6 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 179498 melee ticks, 80403 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 81 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 56668 sent, 50461 reached their opponent, 9906 virtual hits (19.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 608 over 8 battles (76.0 per battle, most in one battle 84). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.7 | 165 / 280 | 2.01 | 19.3% | 41587 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 19.3% | 165 |
| rz.Aleph 0.34 | 2.1 | 15.4% | 56 |
| cx.mini.Nimrod 0.55 | 2.9 | 13.0% | 27 |
| djc.DynaBot 0.1.1 | 4.3 | 10.5% | 15 |
| br2.MobyDickBot 1.6 | 5.1 | 9.4% | 9 |
| rdt199.Warlord 0.73 | 6.1 | 8.6% | 8 |
| KiraNL.Chupacabra 0.4 | 7.3 | 7.1% | 0 |
| uji.YellohFellah 1.0 | 7.3 | 7.0% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 9.4 | 4.9% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 88.3 | 21 / 35 | 5507 |
| 2 | 1 | 69.4 | 90.2 | 19 / 35 | 5372 |
| 3 | 1 | 69.4 | 89.5 | 20 / 35 | 5131 |
| 4 | 1 | 68.6 | 87.0 | 18 / 35 | 5090 |
| 5 | 1 | 70.4 | 91.4 | 23 / 35 | 5536 |
| 6 | 1 | 68.1 | 84.1 | 20 / 35 | 4991 |
| 7 | 1 | 69.6 | 90.8 | 23 / 35 | 4856 |
| 8 | 1 | 69.1 | 88.6 | 21 / 35 | 5104 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 87 | 71% |
| cx.mini.Nimrod 0.55 | 41 | 83% |
| djc.DynaBot 0.1.1 | 34 | 79% |
| br2.MobyDickBot 1.6 | 19 | 89% |
| rdt199.Warlord 0.73 | 18 | 83% |
| uji.YellohFellah 1.0 | 9 | 89% |
| stelo.MirrorNano 1.3 | 1 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 42 | 36% | 114 |
| cx.mini.Nimrod 0.55 | 19 | 16% | 40 |
| djc.DynaBot 0.1.1 | 16 | 14% | 34 |
| rdt199.Warlord 0.73 | 13 | 11% | 32 |
| KiraNL.Chupacabra 0.4 | 8 | 7% | 15 |
| br2.MobyDickBot 1.6 | 7 | 6% | 23 |
| uji.YellohFellah 1.0 | 7 | 6% | 14 |
| stelo.MirrorNano 1.3 | 3 | 3% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 200381 melee ticks, 71598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 62143 sent, 55921 reached their opponent, 8113 virtual hits (14.5% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 440 over 8 battles (55.0 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.2 | 180 / 280 | 2.06 | 19.3% | 38597 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 19.3% | 180 |
| bts.wiki.RipCurl 0.9b | 2.3 | 14.3% | 31 |
| nat.PallasHawk 1.0 | 3.4 | 12.6% | 31 |
| darkcanuck.Leon 1.01 | 3.6 | 12.2% | 26 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.5% | 6 |
| jrm.Test0 1.0 | 6.3 | 7.7% | 2 |
| cs.sheldor.Talon 1.1 | 7.0 | 6.9% | 2 |
| jp.Perpy 16.0 | 8.4 | 5.8% | 1 |
| stuff.Vlad 0.1 | 9.1 | 5.3% | 0 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.4% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 88.9 | 23 / 35 | 4614 |
| 2 | 1 | 68.2 | 86.3 | 20 / 35 | 4442 |
| 3 | 1 | 69.7 | 89.8 | 23 / 35 | 4925 |
| 4 | 1 | 69.6 | 89.8 | 24 / 35 | 4858 |
| 5 | 1 | 68.2 | 86.7 | 22 / 35 | 4561 |
| 6 | 1 | 70.3 | 91.7 | 27 / 35 | 4970 |
| 7 | 1 | 67.9 | 83.2 | 18 / 35 | 4916 |
| 8 | 1 | 70.2 | 88.9 | 23 / 35 | 5311 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 78 | 87% |
| nat.PallasHawk 1.0 | 52 | 79% |
| darkcanuck.Leon 1.01 | 41 | 83% |
| brainfade.melee.Genghis 0.36 | 27 | 100% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 3 | 67% |
| jrm.Test0 1.0 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 645. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 25 | 25% | 80 |
| darkcanuck.Leon 1.01 | 20 | 20% | 65 |
| nat.PallasHawk 1.0 | 20 | 20% | 65 |
| cs.sheldor.Talon 1.1 | 11 | 11% | 17 |
| jrm.Test0 1.0 | 11 | 11% | 13 |
| brainfade.melee.Genghis 0.36 | 8 | 8% | 24 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 3 |
| stuff.Vlad 0.1 | 2 | 2% | 7 |
| jp.Perpy 16.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 164783 melee ticks, 45486 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 54413 sent, 48134 reached their opponent, 8480 virtual hits (17.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 490 over 8 battles (61.3 per battle, most in one battle 70). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 84.5 | 124 / 280 | 2.40 | 17.5% | 39653 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.1 | 17.5% | 124 |
| mn.Combat 3.25.0 | 2.4 | 15.9% | 73 |
| ags.Glacier 0.2.11 | 2.5 | 15.8% | 48 |
| shinh.Entangled 0.3 | 4.1 | 12.3% | 22 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.5% | 11 |
| apc.Colossus2 0.17 | 6.0 | 8.1% | 2 |
| stelo.Wang 1.0 | 7.0 | 6.3% | 1 |
| maribo.FollowFire 1 | 8.4 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 82.5 | 17 / 35 | 4342 |
| 2 | 1 | 68.6 | 89.5 | 17 / 35 | 4704 |
| 3 | 2 | 65.2 | 77.8 | 12 / 35 | 4670 |
| 4 | 1 | 67.3 | 85.1 | 12 / 35 | 4869 |
| 5 | 1 | 67.3 | 83.2 | 15 / 35 | 4984 |
| 6 | 1 | 67.7 | 84.8 | 14 / 35 | 5281 |
| 7 | 1 | 69.7 | 87.9 | 21 / 35 | 5595 |
| 8 | 1 | 68.0 | 85.1 | 16 / 35 | 5208 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 66 | 73% |
| ags.Glacier 0.2.11 | 64 | 73% |
| shinh.Entangled 0.3 | 27 | 70% |
| gh.micro.Gruweltje 0.7 | 14 | 64% |
| apc.Colossus2 0.17 | 2 | 50% |

Hadur died in 158 of 280 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 51 | 32% | 90 |
| mn.Combat 3.25.0 | 40 | 25% | 93 |
| shinh.Entangled 0.3 | 29 | 18% | 48 |
| gh.micro.Gruweltje 0.7 | 22 | 14% | 33 |
| stelo.Wang 1.0 | 7 | 4% | 8 |
| maribo.FollowFire 1 | 4 | 3% | 4 |
| apc.Colossus2 0.17 | 4 | 3% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 192845 melee ticks, 73424 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54129 sent, 47503 reached their opponent, 7839 virtual hits (16.5% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27mcdwwqsq against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.9 | 97.8 | 266 / 280 | 1.18 | 26.3% | 61372 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 26.3% | 266 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.0% | 9 |
| sanyi.mikrobi.Roberto 1.0 | 3.4 | 11.0% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 10.5% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.1 | 9.7% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.1 | 9.0% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.4 | 9.0% | 2 |
| pa.Improved 1.0 | 8.0 | 6.7% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 95.4 | 32 / 35 | 7252 |
| 2 | 1 | 75.4 | 99.6 | 34 / 35 | 7420 |
| 3 | 1 | 75.7 | 98.9 | 34 / 35 | 8169 |
| 4 | 1 | 74.1 | 96.1 | 31 / 35 | 7366 |
| 5 | 1 | 75.4 | 98.2 | 34 / 35 | 7967 |
| 6 | 1 | 75.3 | 100.0 | 35 / 35 | 7776 |
| 7 | 1 | 75.0 | 97.1 | 33 / 35 | 7713 |
| 8 | 1 | 74.8 | 96.8 | 33 / 35 | 7709 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 160 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 58 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 32 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 10 | 100% |
| pa.Improved 1.0 | 7 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 67% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 14 of 280 rounds, at a mean tick of 536. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 9 | 64% | 140 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 14% | 68 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 7% | 38 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 7% | 7 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 7% | 5 |
| pa.Improved 1.0 | 0 | 0% | 9 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 9 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 157848 melee ticks, 66181 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 44732 sent, 39492 reached their opponent, 11346 virtual hits (28.7% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 799 over 8 battles (99.9 per battle, most in one battle 120). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 92.8 | 214 / 280 | 1.65 | 21.7% | 53040 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.7% | 214 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.9% | 17 |
| mld.DustBunny 3.8 | 3.4 | 12.7% | 5 |
| emp.Yngwie 1.11 | 3.4 | 12.3% | 30 |
| kawigi.robot.Girl 1.2 | 5.4 | 9.0% | 13 |
| cb.nano.Insomnia 1.0 | 5.8 | 8.6% | 1 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.7% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.6% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.8% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 90.8 | 24 / 35 | 6342 |
| 2 | 1 | 73.3 | 97.1 | 31 / 35 | 6689 |
| 3 | 1 | 71.6 | 90.8 | 23 / 35 | 6532 |
| 4 | 1 | 71.9 | 90.5 | 25 / 35 | 6541 |
| 5 | 1 | 71.7 | 91.7 | 25 / 35 | 6369 |
| 6 | 1 | 73.1 | 94.3 | 30 / 35 | 6873 |
| 7 | 1 | 73.0 | 93.3 | 28 / 35 | 6853 |
| 8 | 1 | 72.9 | 94.0 | 28 / 35 | 6841 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 79 | 94% |
| kawigi.micro.Shiz 1.1 | 69 | 94% |
| mld.DustBunny 3.8 | 52 | 98% |
| kawigi.robot.Girl 1.2 | 17 | 71% |
| divineomega.TrialBot 0.003 | 6 | 100% |
| cb.nano.Insomnia 1.0 | 5 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 16 | 24% | 102 |
| kawigi.micro.Shiz 1.1 | 16 | 24% | 56 |
| kawigi.robot.Girl 1.2 | 12 | 18% | 15 |
| mld.DustBunny 3.8 | 9 | 14% | 66 |
| cb.nano.Insomnia 1.0 | 5 | 8% | 14 |
| Grystrion.TrackerWO 1.0 | 4 | 6% | 5 |
| divineomega.TrialBot 0.003 | 2 | 3% | 15 |
| lambdaxy.TBot 0.1 | 1 | 2% | 5 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 264 rounds): 204994 melee ticks, 65162 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 6.

Targeting waves (264 rounds): 64338 sent, 58086 reached their opponent, 10642 virtual hits (18.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 492 over 8 battles (61.5 per battle, most in one battle 72). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.0 | 216 / 280 | 1.54 | 22.4% | 57144 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.4% | 216 |
| gh.Griezel 0.5.2 | 2.0 | 15.0% | 34 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.7% | 6 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.4% | 20 |
| bvh.fnr.Fenrir 0.36l | 4.8 | 9.6% | 1 |
| tvv.nano.Polaris 1.2 | 6.1 | 7.9% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.6% | 1 |
| asd.Cthulhu 1.3 | 8.5 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.5% | 1 |
| repositorio.NanoStep 1.0 | 9.3 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 92.4 | 28 / 35 | 6845 |
| 2 | 1 | 72.5 | 92.7 | 23 / 35 | 6874 |
| 3 | 1 | 72.9 | 94.6 | 29 / 35 | 6897 |
| 4 | 1 | 74.4 | 96.2 | 29 / 35 | 7725 |
| 5 | 1 | 73.6 | 95.9 | 28 / 35 | 7218 |
| 6 | 1 | 73.6 | 95.2 | 27 / 35 | 7075 |
| 7 | 1 | 72.3 | 89.8 | 24 / 35 | 7072 |
| 8 | 1 | 73.8 | 95.6 | 28 / 35 | 7438 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 102 | 86% |
| techdude.forest.FlamingForest 1.1 | 70 | 90% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 35 | 94% |
| bvh.fnr.Fenrir 0.36l | 17 | 100% |
| stelo.IntrinsicVolatility 1.4 | 6 | 83% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| tvv.nano.Polaris 1.2 | 3 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 1017. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 19 | 29% | 112 |
| techdude.forest.FlamingForest 1.1 | 15 | 23% | 65 |
| bvh.fnr.Fenrir 0.36l | 12 | 18% | 26 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 7 | 11% | 39 |
| stelo.IntrinsicVolatility 1.4 | 5 | 8% | 14 |
| divineomega.DivineBot 1.9.4.5 | 3 | 5% | 11 |
| asd.Cthulhu 1.3 | 2 | 3% | 3 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 7 |
| repositorio.NanoStep 1.0 | 1 | 2% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 220171 melee ticks, 92479 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68410 sent, 62358 reached their opponent, 11607 virtual hits (18.6% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 762 over 8 battles (95.3 per battle, most in one battle 113). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.6 | 214 / 280 | 1.58 | 22.4% | 59297 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.4% | 214 |
| cx.BlestPain 1.41 | 2.4 | 12.8% | 23 |
| et.Predator 1.8 | 3.1 | 12.4% | 19 |
| oog.melee.Mercutio 1.0 | 3.5 | 12.4% | 20 |
| ahf.NanoAndrew .4 | 5.4 | 9.7% | 2 |
| maribo.melee.BMV 0.1 | 5.8 | 9.0% | 0 |
| nic.Nicator 2.4 | 6.9 | 7.7% | 2 |
| tex.Longbot 0.4 | 8.3 | 5.6% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.8 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 88.9 | 22 / 35 | 7480 |
| 2 | 1 | 73.3 | 94.3 | 26 / 35 | 7591 |
| 3 | 1 | 72.3 | 93.0 | 26 / 35 | 6893 |
| 4 | 1 | 71.8 | 89.2 | 22 / 35 | 7046 |
| 5 | 1 | 73.6 | 96.8 | 28 / 35 | 7449 |
| 6 | 1 | 72.8 | 91.4 | 28 / 35 | 7342 |
| 7 | 1 | 74.8 | 98.4 | 31 / 35 | 8024 |
| 8 | 1 | 74.1 | 96.8 | 31 / 35 | 7472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 86 | 88% |
| oog.melee.Mercutio 1.0 | 69 | 88% |
| cx.BlestPain 1.41 | 69 | 83% |
| maribo.melee.BMV 0.1 | 8 | 100% |
| ahf.NanoAndrew .4 | 6 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |
| nic.Nicator 2.4 | 3 | 67% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 978. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 27 | 41% | 93 |
| et.Predator 1.8 | 14 | 21% | 75 |
| oog.melee.Mercutio 1.0 | 11 | 17% | 66 |
| maribo.melee.BMV 0.1 | 6 | 9% | 17 |
| ahf.NanoAndrew .4 | 3 | 5% | 14 |
| nic.Nicator 2.4 | 2 | 3% | 6 |
| tex.Longbot 0.4 | 2 | 3% | 3 |
| goblin.Bender 2.4 | 1 | 2% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 203180 melee ticks, 153871 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 6.

Targeting waves (264 rounds): 63989 sent, 57994 reached their opponent, 12799 virtual hits (22.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27mcdwwqsq against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 709 over 8 battles (88.6 per battle, most in one battle 109). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 96.1 | 237 / 280 | 1.31 | 24.7% | 49036 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 24.7% | 237 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.2% | 12 |
| uji.DBH 1.1 | 2.6 | 12.9% | 13 |
| sigterm.Sigterm 1.0 | 4.4 | 10.3% | 9 |
| ratosh.Nobo 0.21 | 5.6 | 8.9% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 5.8 | 8.8% | 1 |
| spinnercat.Robovirus 2.718 | 6.4 | 8.2% | 4 |
| stelo.WangRobot 1.0 | 8.1 | 6.8% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 6.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 97.5 | 32 / 35 | 6131 |
| 2 | 1 | 73.9 | 98.6 | 33 / 35 | 6747 |
| 3 | 1 | 71.7 | 93.6 | 25 / 35 | 5749 |
| 4 | 1 | 72.8 | 95.4 | 29 / 35 | 6255 |
| 5 | 1 | 73.0 | 97.1 | 29 / 35 | 6267 |
| 6 | 1 | 72.7 | 93.9 | 30 / 35 | 6163 |
| 7 | 1 | 72.5 | 96.1 | 30 / 35 | 5953 |
| 8 | 1 | 72.3 | 96.4 | 29 / 35 | 5771 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 84 | 88% |
| agd.Mooserwirt2 2.7 | 73 | 95% |
| sigterm.Sigterm 1.0 | 50 | 92% |
| kawigi.mini.Fhqwhgads 1.1 | 20 | 95% |
| stelo.WangRobot 1.0 | 16 | 94% |
| ratosh.Nobo 0.21 | 9 | 89% |
| spinnercat.Robovirus 2.718 | 4 | 75% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 14 | 33% | 63 |
| sigterm.Sigterm 1.0 | 10 | 23% | 39 |
| agd.Mooserwirt2 2.7 | 9 | 21% | 89 |
| ratosh.Nobo 0.21 | 5 | 12% | 16 |
| spinnercat.Robovirus 2.718 | 2 | 5% | 15 |
| stelo.WangRobot 1.0 | 2 | 5% | 13 |
| kawigi.mini.Fhqwhgads 1.1 | 1 | 2% | 29 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 13 |

Posture (Hadur's M records, 263 rounds): 169320 melee ticks, 65788 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 80 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 49828 sent, 44377 reached their opponent, 10659 virtual hits (24.0% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 678 over 8 battles (84.8 per battle, most in one battle 100). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 98.3 | 264 / 280 | 1.15 | 23.3% | 57523 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.3% | 264 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.0% | 5 |
| mld.Infinity 2.2 | 4.0 | 11.4% | 1 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.6% | 2 |
| erdnis.Rover 0.3 | 4.0 | 11.3% | 6 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.3% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.3% | 0 |
| pac.ABC 2.1 | 8.1 | 6.3% | 1 |
| pbg.R2D2 1.0 | 8.9 | 5.5% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 98.4 | 33 / 35 | 7047 |
| 2 | 1 | 74.0 | 96.8 | 31 / 35 | 7154 |
| 3 | 1 | 74.4 | 99.7 | 34 / 35 | 7115 |
| 4 | 1 | 74.9 | 99.0 | 33 / 35 | 7569 |
| 5 | 1 | 74.5 | 97.5 | 33 / 35 | 7238 |
| 6 | 1 | 74.8 | 97.5 | 32 / 35 | 7410 |
| 7 | 1 | 74.2 | 97.8 | 34 / 35 | 7028 |
| 8 | 1 | 74.4 | 99.7 | 34 / 35 | 6962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 147 | 97% |
| krillr.mini.JointStrike 2.0.0 | 60 | 97% |
| erdnis.Rover 0.3 | 32 | 97% |
| mld.Infinity 2.2 | 13 | 100% |
| patson.PatsonTestBot 1.0 | 8 | 100% |
| pac.ABC 2.1 | 7 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 771. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 29% | 78 |
| erdnis.Rover 0.3 | 5 | 29% | 51 |
| krillr.mini.JointStrike 2.0.0 | 2 | 12% | 49 |
| mld.Infinity 2.2 | 2 | 12% | 33 |
| mbh.Mbh 0.1 | 2 | 12% | 9 |
| pac.ABC 2.1 | 0 | 0% | 19 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 16 |
| pbg.R2D2 1.0 | 0 | 0% | 16 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 160603 melee ticks, 49414 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 80 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 5.

Targeting waves (264 rounds): 52262 sent, 46269 reached their opponent, 10870 virtual hits (23.5% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 593 over 8 battles (74.1 per battle, most in one battle 91). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.5 | 229 / 280 | 1.31 | 23.2% | 59956 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.2% | 229 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.0% | 28 |
| fwb.Nine 1.0.1 | 3.5 | 10.9% | 6 |
| catcat20.Rabbit 0.001 | 4.0 | 10.7% | 12 |
| nz.jdc.nano.GridFu 1.0 | 4.6 | 10.2% | 2 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.4% | 0 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.5% | 3 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 97.5 | 28 / 35 | 7670 |
| 2 | 1 | 74.9 | 98.7 | 32 / 35 | 7860 |
| 3 | 1 | 74.4 | 98.1 | 31 / 35 | 7454 |
| 4 | 1 | 73.2 | 95.6 | 25 / 35 | 7248 |
| 5 | 1 | 72.8 | 93.0 | 25 / 35 | 7398 |
| 6 | 1 | 73.8 | 95.9 | 29 / 35 | 7270 |
| 7 | 1 | 73.5 | 94.9 | 28 / 35 | 7355 |
| 8 | 1 | 74.7 | 98.4 | 31 / 35 | 7701 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 124 | 88% |
| fwb.Nine 1.0.1 | 53 | 92% |
| catcat20.Rabbit 0.001 | 44 | 84% |
| nz.jdc.nano.GridFu 1.0 | 16 | 94% |
| m3thos.mini.Eva01 0.5.5 | 14 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 75% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1067. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 28 | 55% | 124 |
| catcat20.Rabbit 0.001 | 9 | 18% | 58 |
| fwb.Nine 1.0.1 | 7 | 14% | 23 |
| ntc.ControlledChaos 1.1.4 | 3 | 6% | 6 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 23 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 27 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 11 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 5 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 208903 melee ticks, 72852 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 732 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 404 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 62391 sent, 56489 reached their opponent, 12851 virtual hits (22.7% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 439 over 8 battles (54.9 per battle, most in one battle 74). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 94.6 | 221 / 280 | 1.49 | 22.2% | 55068 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.2% | 221 |
| eem.EvBot v4.6.16 | 2.0 | 15.7% | 39 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.3% | 8 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.6% | 7 |
| eld.Hmm 1.0 | 5.1 | 8.3% | 5 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.6% | 0 |
| fire219.CatBot 1.0 | 7.5 | 6.2% | 0 |
| PSW.Relentless 0.1 | 8.1 | 5.6% | 0 |
| el.JumpShoot 0.2 | 8.4 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 91.7 | 26 / 35 | 6948 |
| 2 | 1 | 72.9 | 93.3 | 27 / 35 | 7003 |
| 3 | 1 | 73.6 | 95.6 | 26 / 35 | 7426 |
| 4 | 1 | 72.6 | 93.7 | 27 / 35 | 6575 |
| 5 | 1 | 73.5 | 96.8 | 30 / 35 | 6983 |
| 6 | 1 | 73.5 | 96.5 | 31 / 35 | 7006 |
| 7 | 1 | 73.4 | 95.6 | 27 / 35 | 6864 |
| 8 | 1 | 72.1 | 93.3 | 27 / 35 | 6263 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 162 | 90% |
| cf.RiO.RiOx 4.2.1 | 35 | 89% |
| dummy.mini.Scimitar 1.01 | 30 | 93% |
| eld.Hmm 1.0 | 16 | 88% |
| el.JumpShoot 0.2 | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 1129. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 23 | 39% | 124 |
| cf.RiO.RiOx 4.2.1 | 14 | 24% | 49 |
| dummy.mini.Scimitar 1.01 | 13 | 22% | 63 |
| eld.Hmm 1.0 | 5 | 8% | 32 |
| PSW.Relentless 0.1 | 3 | 5% | 4 |
| fire219.CatBot 1.0 | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 3 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 228020 melee ticks, 107554 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 77 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63218 sent, 57227 reached their opponent, 10274 virtual hits (18.0% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27mcdwwqsq against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 634 over 8 battles (79.3 per battle, most in one battle 96). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.0 | 175 / 280 | 1.64 | 22.5% | 44235 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.5% | 175 |
| pe.SandboxDT 2.71m | 2.1 | 17.1% | 65 |
| kvk.HebusLeTroll 0.35 | 3.0 | 14.9% | 22 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.4% | 17 |
| bigpete.Stewie 1.0 | 5.0 | 10.5% | 2 |
| yk.JahRoslav 1.1 | 6.5 | 6.3% | 0 |
| gg.Squaraus 0.6 | 7.3 | 5.5% | 0 |
| tad.Dalek98 0.98 | 7.5 | 5.4% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.6 | 26 / 35 | 5668 |
| 2 | 1 | 73.0 | 96.4 | 27 / 35 | 5983 |
| 3 | 1 | 71.1 | 90.4 | 20 / 35 | 5738 |
| 4 | 1 | 70.4 | 88.9 | 22 / 35 | 5238 |
| 5 | 1 | 70.3 | 90.0 | 18 / 35 | 5085 |
| 6 | 1 | 70.3 | 90.4 | 18 / 35 | 5181 |
| 7 | 1 | 71.5 | 93.2 | 23 / 35 | 5632 |
| 8 | 1 | 71.6 | 92.1 | 21 / 35 | 5710 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 96 | 56% |
| jlm.javaDisturbance 0.59 | 66 | 91% |
| kvk.HebusLeTroll 0.35 | 54 | 80% |
| bigpete.Stewie 1.0 | 17 | 94% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 1010. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 56 | 53% | 123 |
| kvk.HebusLeTroll 0.35 | 27 | 26% | 61 |
| jlm.javaDisturbance 0.59 | 19 | 18% | 66 |
| bigpete.Stewie 1.0 | 2 | 2% | 19 |
| tad.Dalek98 0.98 | 1 | 1% | 3 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |
| yk.JahRoslav 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 202244 melee ticks, 77047 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 4.

Targeting waves (266 rounds): 57625 sent, 52323 reached their opponent, 7644 virtual hits (14.6% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.6 | 98.5 | 266 / 280 | 1.14 | 24.2% | 62327 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 24.2% | 266 |
| pe.SandboxLump 1.52 | 2.1 | 15.0% | 5 |
| cre.Karolos 0.32 | 2.9 | 13.9% | 7 |
| stelo.AreaTargetingBot 1.1 | 5.1 | 9.4% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 9.0% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.6 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 5.8 | 8.6% | 0 |
| sample.Walls 1.0 | 8.0 | 7.4% | 1 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.3 | 97.5 | 33 / 35 | 7443 |
| 2 | 1 | 75.8 | 100.0 | 35 / 35 | 7593 |
| 3 | 1 | 75.6 | 98.4 | 33 / 35 | 7885 |
| 4 | 1 | 75.2 | 97.8 | 32 / 35 | 7584 |
| 5 | 1 | 76.0 | 98.4 | 33 / 35 | 8163 |
| 6 | 1 | 75.4 | 97.1 | 33 / 35 | 7892 |
| 7 | 1 | 76.0 | 99.7 | 34 / 35 | 8123 |
| 8 | 1 | 75.3 | 98.7 | 33 / 35 | 7644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 105 | 100% |
| cre.Karolos 0.32 | 105 | 97% |
| stelo.RamTrackSurfer 1.2 | 30 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 10 | 100% |
| cw.megas.Blade 0.8 | 7 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| stelo.AreaTargetingBot 1.1 | 6 | 100% |

Hadur died in 14 of 280 rounds, at a mean tick of 689. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cre.Karolos 0.32 | 10 | 71% | 75 |
| pe.SandboxLump 1.52 | 3 | 21% | 116 |
| stelo.AreaTargetingBot 1.1 | 1 | 7% | 14 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 32 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 16 |
| cw.megas.Blade 0.8 | 0 | 0% | 11 |
| sample.Walls 1.0 | 0 | 0% | 10 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 151221 melee ticks, 57652 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45379 sent, 39158 reached their opponent, 12437 virtual hits (31.8% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 570 over 8 battles (71.3 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.2 | 144 / 280 | 2.25 | 18.9% | 42795 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 18.9% | 144 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.0% | 44 |
| florent.XSeries.X2 0.12 | 2.9 | 13.4% | 39 |
| davidalves.Phoenix 0.54 | 4.3 | 12.0% | 28 |
| pedersen.Ugluk 1.1.1 | 4.9 | 11.4% | 16 |
| oog.melee.Corsair 1.0 | 5.8 | 10.0% | 8 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.5% | 1 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.6% | 2 |
| as.FrankTheTank 1.3 | 8.8 | 4.8% | 0 |
| evd.X1 0.01 | 9.4 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 86.0 | 17 / 35 | 5237 |
| 2 | 1 | 70.3 | 90.5 | 21 / 35 | 5471 |
| 3 | 1 | 69.5 | 90.2 | 18 / 35 | 5371 |
| 4 | 1 | 68.9 | 85.7 | 17 / 35 | 5501 |
| 5 | 1 | 68.2 | 85.1 | 19 / 35 | 4869 |
| 6 | 1 | 69.5 | 86.3 | 21 / 35 | 5610 |
| 7 | 1 | 68.0 | 82.9 | 14 / 35 | 5370 |
| 8 | 1 | 68.3 | 82.5 | 17 / 35 | 5366 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 62 | 69% |
| florent.XSeries.X2 0.12 | 48 | 73% |
| pedersen.Ugluk 1.1.1 | 29 | 76% |
| davidalves.Phoenix 0.54 | 27 | 74% |
| oog.melee.Corsair 1.0 | 26 | 85% |
| as.FrankTheTank 1.3 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 139 of 280 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 43 | 31% | 85 |
| florent.XSeries.X2 0.12 | 38 | 27% | 72 |
| davidalves.Phoenix 0.54 | 22 | 16% | 43 |
| pedersen.Ugluk 1.1.1 | 16 | 12% | 30 |
| oog.melee.Corsair 1.0 | 9 | 6% | 35 |
| lunchie.Lunchbox 0.93 | 5 | 4% | 6 |
| as.FrankTheTank 1.3 | 2 | 1% | 4 |
| stelo.SoJNanoMelee 1.1 | 2 | 1% | 4 |
| evd.X1 0.01 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 181038 melee ticks, 64650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 56557 sent, 50292 reached their opponent, 9368 virtual hits (18.6% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 455 over 8 battles (56.9 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.4 | 197 / 280 | 1.95 | 20.1% | 41548 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.1% | 197 |
| voidious.mini.BrokenSword 2.0.3 | 2.0 | 13.5% | 23 |
| voidious.micro.BlitzBat 1.05 | 3.3 | 12.8% | 15 |
| jdw.Hurricane 1.4 | 3.8 | 11.8% | 19 |
| ds.Oo 2.2 | 5.5 | 9.0% | 10 |
| gre.svman4.Morfeas 1.4.1 | 5.8 | 8.9% | 11 |
| awesomeness.Elite 1.0 | 6.8 | 7.8% | 4 |
| adt.Ar2 1.1 | 8.3 | 6.5% | 1 |
| gjr.Cephalosporin 0.1 | 9.3 | 5.1% | 1 |
| amk.ChumbaMini 0.2 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 92.1 | 25 / 35 | 5469 |
| 2 | 1 | 71.2 | 91.4 | 25 / 35 | 5330 |
| 3 | 1 | 70.0 | 89.2 | 24 / 35 | 5129 |
| 4 | 1 | 70.3 | 87.9 | 26 / 35 | 5358 |
| 5 | 1 | 69.4 | 88.3 | 23 / 35 | 5042 |
| 6 | 1 | 70.8 | 91.7 | 27 / 35 | 5157 |
| 7 | 1 | 69.3 | 87.3 | 23 / 35 | 4850 |
| 8 | 1 | 69.8 | 87.6 | 24 / 35 | 5213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 60 | 98% |
| voidious.mini.BrokenSword 2.0.3 | 59 | 88% |
| jdw.Hurricane 1.4 | 42 | 90% |
| ds.Oo 2.2 | 17 | 94% |
| awesomeness.Elite 1.0 | 15 | 80% |
| gre.svman4.Morfeas 1.4.1 | 12 | 75% |
| adt.Ar2 1.1 | 10 | 90% |
| amk.ChumbaMini 0.2 | 1 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 603. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 26 | 31% | 71 |
| voidious.micro.BlitzBat 1.05 | 14 | 17% | 54 |
| jdw.Hurricane 1.4 | 10 | 12% | 38 |
| gre.svman4.Morfeas 1.4.1 | 10 | 12% | 28 |
| awesomeness.Elite 1.0 | 10 | 12% | 20 |
| ds.Oo 2.2 | 9 | 11% | 40 |
| adt.Ar2 1.1 | 4 | 5% | 12 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 10 |
| amk.ChumbaMini 0.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 160083 melee ticks, 33858 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54654 sent, 48538 reached their opponent, 8520 virtual hits (17.6% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 592 over 8 battles (74.0 per battle, most in one battle 87). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 95.5 | 227 / 280 | 1.41 | 23.1% | 63755 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.1% | 227 |
| ak.Fermat 2.0 | 2.0 | 14.9% | 31 |
| lrem.Spectre 0.4.4 | 3.1 | 12.3% | 7 |
| shu.nitro.LENIN .T34 | 4.1 | 11.6% | 11 |
| js.PinBall 1.6 | 5.3 | 9.7% | 0 |
| jaybot.adv.bots.JayBot 2.0 | 5.5 | 9.8% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.1% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.9% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.4% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 95.9 | 30 / 35 | 8169 |
| 2 | 1 | 75.1 | 95.2 | 30 / 35 | 8649 |
| 3 | 1 | 73.7 | 94.3 | 28 / 35 | 7592 |
| 4 | 1 | 74.3 | 95.2 | 26 / 35 | 8004 |
| 5 | 1 | 74.6 | 98.4 | 31 / 35 | 7693 |
| 6 | 1 | 73.4 | 93.0 | 26 / 35 | 7781 |
| 7 | 1 | 74.4 | 95.9 | 29 / 35 | 7730 |
| 8 | 1 | 74.6 | 95.9 | 27 / 35 | 8137 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 119 | 90% |
| lrem.Spectre 0.4.4 | 57 | 93% |
| shu.nitro.LENIN .T34 | 42 | 90% |
| jaybot.adv.bots.JayBot 2.0 | 12 | 83% |
| js.PinBall 1.6 | 11 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 8 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 24 | 45% | 114 |
| shu.nitro.LENIN .T34 | 9 | 17% | 57 |
| lrem.Spectre 0.4.4 | 9 | 17% | 55 |
| jaybot.adv.bots.JayBot 2.0 | 7 | 13% | 21 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 15 |
| js.PinBall 1.6 | 1 | 2% | 15 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 1 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 201367 melee ticks, 69111 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 61491 sent, 55227 reached their opponent, 13380 virtual hits (24.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 418 over 8 battles (52.3 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.2 | 243 / 280 | 1.52 | 22.1% | 51582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.1% | 243 |
| mk.Alpha 0.2.1 | 2.1 | 13.8% | 25 |
| EH.Eagle 1.0.6 | 2.9 | 11.4% | 4 |
| wee.Gem 1.8.4 | 5.4 | 9.0% | 3 |
| sheldor.melee.nano.TestMelee 0.1 | 5.6 | 8.8% | 3 |
| throxbot.ThroxBot 0.1 | 6.0 | 8.3% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 6.6 | 8.2% | 0 |
| joe.ADinosaur 1.0 | 7.5 | 7.4% | 0 |
| caimano.Furia_Ceca 0.22 | 8.0 | 7.1% | 1 |
| cs.Grudge 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 70.2 | 19 / 35 | 6189 |
| 2 | 1 | 73.7 | 96.8 | 32 / 35 | 7172 |
| 3 | 1 | 73.7 | 99.7 | 34 / 35 | 6632 |
| 4 | 1 | 72.5 | 96.8 | 32 / 35 | 6054 |
| 5 | 1 | 73.5 | 98.7 | 34 / 35 | 6580 |
| 6 | 1 | 72.2 | 94.6 | 28 / 35 | 6165 |
| 7 | 1 | 73.0 | 98.1 | 31 / 35 | 6356 |
| 8 | 1 | 73.4 | 99.0 | 33 / 35 | 6434 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 151 | 96% |
| EH.Eagle 1.0.6 | 56 | 98% |
| throxbot.ThroxBot 0.1 | 17 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 83% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 5 | 100% |
| wee.Gem 1.8.4 | 4 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 592. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 14 | 38% | 121 |
| EH.Eagle 1.0.6 | 7 | 19% | 67 |
| throxbot.ThroxBot 0.1 | 4 | 11% | 16 |
| joe.ADinosaur 1.0 | 4 | 11% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 8% | 13 |
| wee.Gem 1.8.4 | 2 | 5% | 18 |
| cs.Grudge 1.0 | 2 | 5% | 3 |
| caimano.Furia_Ceca 0.22 | 1 | 3% | 13 |
| sheldor.melee.nano.TestMelee 0.1 | 0 | 0% | 14 |

Posture (Hadur's M records, 264 rounds): 164376 melee ticks, 46560 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 53 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51391 sent, 45215 reached their opponent, 10301 virtual hits (22.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 504 over 8 battles (63.0 per battle, most in one battle 78). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.7 | 209 / 280 | 1.66 | 20.5% | 42418 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.5% | 209 |
| kid.test.NightFox .2 | 2.0 | 14.3% | 23 |
| pfvicm.Sobieski 7.2.3b | 3.6 | 11.2% | 9 |
| uji.Antique 1.0 | 3.6 | 11.5% | 25 |
| qohnil.blot.BlotBot 3.61 | 5.1 | 9.8% | 6 |
| amk.ChumbaWumba 0.3 | 6.0 | 8.9% | 6 |
| ahr.ice.Ice 1.0.2 | 6.9 | 7.8% | 3 |
| matt.advanced.Katana 1.0 | 8.3 | 6.1% | 1 |
| stelo.Lifestealer 1.0 | 9.0 | 5.3% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 97.5 | 29 / 35 | 5342 |
| 2 | 1 | 71.6 | 95.6 | 28 / 35 | 5494 |
| 3 | 1 | 69.3 | 88.3 | 24 / 35 | 4903 |
| 4 | 1 | 71.0 | 93.3 | 28 / 35 | 5485 |
| 5 | 1 | 70.7 | 92.7 | 26 / 35 | 5306 |
| 6 | 1 | 69.7 | 90.2 | 22 / 35 | 5142 |
| 7 | 1 | 69.4 | 88.3 | 24 / 35 | 5115 |
| 8 | 1 | 71.6 | 95.9 | 28 / 35 | 5631 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 119 | 94% |
| uji.Antique 1.0 | 52 | 81% |
| qohnil.blot.BlotBot 3.61 | 23 | 87% |
| amk.ChumbaWumba 0.3 | 14 | 86% |
| pfvicm.Sobieski 7.2.3b | 12 | 83% |
| ahr.ice.Ice 1.0.2 | 8 | 88% |
| matt.advanced.Katana 1.0 | 4 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 703. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 21 | 29% | 71 |
| pfvicm.Sobieski 7.2.3b | 17 | 24% | 43 |
| kid.test.NightFox .2 | 14 | 19% | 63 |
| amk.ChumbaWumba 0.3 | 9 | 13% | 25 |
| qohnil.blot.BlotBot 3.61 | 4 | 6% | 38 |
| ahr.ice.Ice 1.0.2 | 3 | 4% | 20 |
| matt.advanced.Katana 1.0 | 3 | 4% | 13 |
| stelo.PianistNano 1.2 | 1 | 1% | 2 |
| stelo.Lifestealer 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 165586 melee ticks, 52719 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 53523 sent, 47377 reached their opponent, 7720 virtual hits (16.3% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 522 over 8 battles (65.3 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.2 | 195 / 280 | 1.70 | 21.2% | 46535 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.2% | 195 |
| zyx.mega.YersiniaPestis 3.1 | 2.1 | 15.0% | 44 |
| deewiant.Anomaly 0.2 | 3.0 | 14.0% | 31 |
| myl.micro.Troodon 1.10 | 4.3 | 11.8% | 5 |
| jok.PheonixM 0.1.2 | 4.6 | 10.6% | 3 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.1% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.4% | 0 |
| DBall.Anarchy 0.1 | 8.1 | 5.0% | 2 |
| ap.Frederick 1.1 | 9.1 | 4.2% | 0 |
| jangs.ns51 1.0 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.7 | 23 / 35 | 5353 |
| 2 | 1 | 72.0 | 92.7 | 25 / 35 | 5631 |
| 3 | 1 | 73.1 | 94.9 | 28 / 35 | 6187 |
| 4 | 1 | 68.8 | 82.9 | 16 / 35 | 5253 |
| 5 | 1 | 72.2 | 92.1 | 23 / 35 | 6057 |
| 6 | 1 | 72.5 | 92.1 | 25 / 35 | 6106 |
| 7 | 1 | 73.1 | 96.5 | 28 / 35 | 6121 |
| 8 | 1 | 72.7 | 94.6 | 27 / 35 | 5827 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 88 | 85% |
| zyx.mega.YersiniaPestis 3.1 | 77 | 82% |
| myl.micro.Troodon 1.10 | 26 | 100% |
| jok.PheonixM 0.1.2 | 23 | 100% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 956. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 32 | 37% | 93 |
| deewiant.Anomaly 0.2 | 31 | 36% | 105 |
| myl.micro.Troodon 1.10 | 9 | 10% | 34 |
| jok.PheonixM 0.1.2 | 8 | 9% | 30 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 8 |
| DBall.Anarchy 0.1 | 2 | 2% | 3 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 3 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 216735 melee ticks, 89621 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 66308 sent, 60432 reached their opponent, 9706 virtual hits (16.1% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27mcdwwqsq against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 406 over 8 battles (50.8 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 86.4 | 150 / 280 | 2.09 | 21.3% | 44645 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.3% | 150 |
| darkcanuck.B26354 1.06 | 2.3 | 15.5% | 61 |
| oog.melee.Capulet 1.2 | 3.4 | 13.4% | 31 |
| stelo.PastFuture 2.3.2 | 3.4 | 14.0% | 21 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.3% | 7 |
| tripphippy.Alice 1.1 | 6.4 | 8.6% | 3 |
| fowl3628800.LightningBolt 2.6.0 | 6.8 | 7.6% | 7 |
| ntc.Opposite 1.5 | 7.4 | 7.6% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 88.9 | 21 / 35 | 5842 |
| 2 | 1 | 71.0 | 91.4 | 25 / 35 | 5503 |
| 3 | 1 | 69.4 | 84.3 | 18 / 35 | 5669 |
| 4 | 1 | 67.7 | 80.0 | 15 / 35 | 5178 |
| 5 | 1 | 69.3 | 87.5 | 18 / 35 | 5608 |
| 6 | 1 | 69.3 | 86.1 | 16 / 35 | 5514 |
| 7 | 1 | 68.3 | 82.1 | 18 / 35 | 5563 |
| 8 | 1 | 70.6 | 90.7 | 19 / 35 | 5768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 81 | 67% |
| stelo.PastFuture 2.3.2 | 42 | 74% |
| oog.melee.Capulet 1.2 | 40 | 80% |
| intruder.PrairieWolf 2.61 | 15 | 80% |
| tripphippy.Alice 1.1 | 13 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 10 | 60% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 130 of 280 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 50 | 38% | 105 |
| oog.melee.Capulet 1.2 | 29 | 22% | 61 |
| stelo.PastFuture 2.3.2 | 26 | 20% | 55 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 8% | 15 |
| intruder.PrairieWolf 2.61 | 7 | 5% | 21 |
| ntc.Opposite 1.5 | 4 | 3% | 8 |
| tripphippy.Alice 1.1 | 2 | 2% | 11 |
| GarmBox.Anger 1.0 | 2 | 2% | 3 |

Posture (Hadur's M records, 267 rounds): 207590 melee ticks, 70684 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 50 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 57487 sent, 51980 reached their opponent, 9507 virtual hits (18.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 572 over 8 battles (71.5 per battle, most in one battle 89). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 84.4 | 135 / 280 | 2.40 | 18.2% | 39632 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.3 | 18.2% | 135 |
| abc.Shadow 3.84i | 1.8 | 17.0% | 85 |
| gh.mini.Griezel 0.2 | 3.0 | 13.0% | 44 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.1% | 6 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.3% | 7 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.5% | 2 |
| timmit.nano.TimDog 0.33 | 6.9 | 6.9% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 8.4 | 5.3% | 0 |
| fm.mammillarias 1.3 | 9.1 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.3 | 17 / 35 | 4995 |
| 2 | 1 | 67.8 | 83.5 | 18 / 35 | 4790 |
| 3 | 2 | 65.1 | 75.6 | 13 / 35 | 4539 |
| 4 | 1 | 68.1 | 84.1 | 14 / 35 | 5125 |
| 5 | 1 | 69.0 | 86.7 | 20 / 35 | 5112 |
| 6 | 1 | 68.5 | 83.8 | 18 / 35 | 5100 |
| 7 | 2 | 66.9 | 82.5 | 13 / 35 | 4847 |
| 8 | 1 | 70.0 | 90.8 | 22 / 35 | 5124 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 95 | 67% |
| gh.mini.Griezel 0.2 | 52 | 75% |
| d414.nano.Quantum 1.0.0 | 25 | 92% |
| spinnercat.micro.Tyger 0.1 | 5 | 60% |
| gh.nano.Grofvuil 0.2 | 4 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 62 | 42% | 117 |
| gh.mini.Griezel 0.2 | 38 | 26% | 77 |
| spinnercat.micro.Tyger 0.1 | 14 | 10% | 23 |
| d414.nano.Quantum 1.0.0 | 12 | 8% | 31 |
| timmit.nano.TimDog 0.33 | 10 | 7% | 14 |
| gh.nano.Grofvuil 0.2 | 4 | 3% | 11 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |
| fm.mammillarias 1.3 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 198821 melee ticks, 59885 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 60946 sent, 54734 reached their opponent, 9535 virtual hits (17.4% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 550 over 8 battles (68.8 per battle, most in one battle 83). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 92.6 | 217 / 280 | 1.66 | 20.7% | 46107 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.7% | 217 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.4% | 38 |
| apc.botM 3.0 | 3.8 | 10.8% | 8 |
| lxx.ConceptA 0.8 | 3.9 | 10.4% | 5 |
| vjik.UnViolation 1.1 | 5.0 | 9.4% | 6 |
| bayen.UbaMicro 1.4 | 5.6 | 8.7% | 4 |
| panzer.Panzer 0.2 | 7.0 | 7.4% | 0 |
| conscience.Electron 1.3g | 8.1 | 6.7% | 0 |
| yk.JahMicro 1.0 | 8.6 | 6.4% | 2 |
| donjezza.Jezza 1.0 | 10.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 94.6 | 30 / 35 | 6030 |
| 2 | 1 | 70.4 | 93.3 | 26 / 35 | 5490 |
| 3 | 1 | 72.0 | 95.6 | 29 / 35 | 6257 |
| 4 | 1 | 70.2 | 91.7 | 26 / 35 | 5508 |
| 5 | 1 | 71.0 | 93.7 | 29 / 35 | 5761 |
| 6 | 1 | 70.4 | 90.5 | 26 / 35 | 5923 |
| 7 | 1 | 70.6 | 93.3 | 27 / 35 | 5536 |
| 8 | 1 | 69.4 | 88.3 | 24 / 35 | 5602 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 129 | 88% |
| apc.botM 3.0 | 33 | 88% |
| lxx.ConceptA 0.8 | 26 | 92% |
| vjik.UnViolation 1.1 | 21 | 95% |
| bayen.UbaMicro 1.4 | 11 | 91% |
| yk.JahMicro 1.0 | 8 | 88% |
| panzer.Panzer 0.2 | 4 | 100% |
| donjezza.Jezza 1.0 | 4 | 100% |
| conscience.Electron 1.3g | 4 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 649. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 17 | 27% | 115 |
| lxx.ConceptA 0.8 | 11 | 17% | 31 |
| vjik.UnViolation 1.1 | 9 | 14% | 42 |
| apc.botM 3.0 | 8 | 13% | 37 |
| conscience.Electron 1.3g | 5 | 8% | 16 |
| bayen.UbaMicro 1.4 | 5 | 8% | 13 |
| panzer.Panzer 0.2 | 5 | 8% | 10 |
| yk.JahMicro 1.0 | 3 | 5% | 10 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 155593 melee ticks, 73554 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50833 sent, 44672 reached their opponent, 8697 virtual hits (19.5% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 562 over 8 battles (70.3 per battle, most in one battle 89). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.1 | 209 / 280 | 1.63 | 21.4% | 47755 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.4% | 209 |
| maribo.Quester 0.3 | 2.0 | 15.3% | 30 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.6% | 20 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.8% | 8 |
| labg.Cataclysm 2.05 | 4.8 | 10.3% | 8 |
| baal.nano.N 1.42 | 6.0 | 8.5% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 8.3% | 4 |
| zyx.micro.Ant 1.1 | 8.4 | 5.4% | 0 |
| sanja.First 0.1 | 8.6 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.7 | 29 / 35 | 6191 |
| 2 | 1 | 72.7 | 92.7 | 27 / 35 | 6385 |
| 3 | 1 | 73.4 | 95.9 | 31 / 35 | 6090 |
| 4 | 1 | 71.3 | 92.7 | 26 / 35 | 5528 |
| 5 | 1 | 71.1 | 91.4 | 21 / 35 | 5667 |
| 6 | 1 | 72.2 | 93.7 | 26 / 35 | 6169 |
| 7 | 1 | 71.2 | 90.8 | 23 / 35 | 5810 |
| 8 | 1 | 72.1 | 93.7 | 26 / 35 | 5915 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 91 | 91% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 83% |
| gre.svman4.Leonidas 1.3.2 | 38 | 97% |
| labg.Cataclysm 2.05 | 28 | 89% |
| kinsen.melee.Angsaichmophobia 1.8c | 12 | 100% |
| baal.nano.N 1.42 | 4 | 100% |
| sanja.First 0.1 | 2 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 23 | 32% | 95 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 15 | 21% | 62 |
| gre.svman4.Leonidas 1.3.2 | 11 | 15% | 40 |
| labg.Cataclysm 2.05 | 8 | 11% | 36 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 11% | 17 |
| baal.nano.N 1.42 | 4 | 6% | 15 |
| zyx.micro.Ant 1.1 | 1 | 1% | 6 |
| sanja.First 0.1 | 1 | 1% | 5 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 219410 melee ticks, 69753 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67480 sent, 61280 reached their opponent, 9466 virtual hits (15.4% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 571 over 8 battles (71.4 per battle, most in one battle 92). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.2 | 180 / 280 | 1.89 | 20.4% | 50584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.4% | 180 |
| kid.Gladiator .7.2 | 2.4 | 15.7% | 37 |
| stelo.Spread 0.9 | 2.6 | 15.1% | 47 |
| jcs.Seth 1.8 | 4.3 | 11.4% | 10 |
| tcf.Reach 3 | 4.9 | 10.5% | 4 |
| cli.Dancer 1.1 | 5.9 | 9.1% | 2 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.RamFire 1.0 | 9.5 | 2.8% | 0 |
| sample.VelociRobot 1.0 | 9.5 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.8 | 19 / 35 | 6312 |
| 2 | 1 | 71.3 | 88.3 | 21 / 35 | 6556 |
| 3 | 1 | 72.2 | 92.4 | 26 / 35 | 6320 |
| 4 | 1 | 72.2 | 92.1 | 24 / 35 | 6521 |
| 5 | 1 | 71.6 | 91.1 | 23 / 35 | 6375 |
| 6 | 1 | 70.9 | 87.9 | 21 / 35 | 6174 |
| 7 | 1 | 71.6 | 90.8 | 23 / 35 | 6266 |
| 8 | 1 | 71.3 | 88.9 | 23 / 35 | 6060 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 107 | 83% |
| stelo.Spread 0.9 | 65 | 78% |
| jcs.Seth 1.8 | 27 | 81% |
| cli.Dancer 1.1 | 8 | 100% |
| tcf.Reach 3 | 6 | 100% |
| ratosh.Wesco 1.4 | 3 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 909. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 35 | 35% | 106 |
| stelo.Spread 0.9 | 26 | 26% | 79 |
| jcs.Seth 1.8 | 17 | 17% | 44 |
| tcf.Reach 3 | 12 | 12% | 23 |
| cli.Dancer 1.1 | 7 | 7% | 19 |
| amk.Punbot.Punbot 0.01 | 2 | 2% | 2 |
| sample.VelociRobot 1.0 | 1 | 1% | 1 |
| ratosh.Wesco 1.4 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 209215 melee ticks, 108827 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 834 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 161 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 62247 sent, 56183 reached their opponent, 9712 virtual hits (17.3% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 431 over 8 battles (53.9 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 85.0 | 113 / 280 | 2.35 | 17.6% | 36223 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.4% | 139 |
| hadur117.Hadur 3.27mcdwwqsq | 1.9 | 17.6% | 113 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.1% | 13 |
| rz.HawkOnFire 0.1 | 3.9 | 11.8% | 3 |
| gh.mini.Gruwel 0.9 | 4.3 | 11.8% | 12 |
| wit.Chuliath 1.0 | 6.4 | 7.0% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.1 | 6.1% | 0 |
| dans.Cinnamon 1.2 | 8.0 | 5.4% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.5 | 5.4% | 1 |
| stelo.MyAgileRobot 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 82.9 | 10 / 35 | 4493 |
| 2 | 2 | 68.3 | 85.4 | 15 / 35 | 4948 |
| 3 | 2 | 66.6 | 85.4 | 11 / 35 | 4287 |
| 4 | 2 | 67.3 | 85.1 | 15 / 35 | 4351 |
| 5 | 1 | 68.8 | 87.6 | 21 / 35 | 4581 |
| 6 | 2 | 67.7 | 85.1 | 16 / 35 | 4668 |
| 7 | 2 | 67.6 | 83.8 | 15 / 35 | 4610 |
| 8 | 2 | 66.7 | 85.1 | 10 / 35 | 4285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 136 | 49% |
| rz.HawkOnFire 0.1 | 22 | 95% |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 72% |
| gh.mini.Gruwel 0.9 | 17 | 76% |
| wit.Chuliath 1.0 | 1 | 0% |

Hadur died in 170 of 280 rounds, at a mean tick of 1066. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 88 | 52% | 152 |
| dmh.robocode.robot.BlackDeath 9.2 | 28 | 16% | 42 |
| gh.mini.Gruwel 0.9 | 21 | 12% | 40 |
| rz.HawkOnFire 0.1 | 18 | 11% | 27 |
| wit.Chuliath 1.0 | 6 | 4% | 7 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 8 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 3 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 181863 melee ticks, 139146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 103 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54272 sent, 48004 reached their opponent, 7801 virtual hits (16.3% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 550 over 8 battles (68.8 per battle, most in one battle 75). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.2 | 242 / 280 | 1.34 | 23.2% | 57400 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.2% | 242 |
| alpha.RainingFire 1.0 | 2.8 | 12.1% | 11 |
| bzdp.Pansy 2.1 | 3.0 | 12.0% | 6 |
| mz.Cork 0.1 | 3.9 | 11.1% | 5 |
| bvh.micro.Freya 0.3 | 5.0 | 10.6% | 9 |
| bvh.mini.Fenrir 0.39 | 6.1 | 9.6% | 1 |
| m3thos.Eva02 0.7.1 | 6.3 | 9.4% | 6 |
| dl.BetterWalls 1.0 | 8.1 | 4.9% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.1 | 3.9% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 98.7 | 34 / 35 | 7463 |
| 2 | 1 | 74.3 | 96.8 | 31 / 35 | 7203 |
| 3 | 1 | 73.5 | 94.3 | 27 / 35 | 7091 |
| 4 | 1 | 73.4 | 94.3 | 28 / 35 | 6780 |
| 5 | 1 | 74.5 | 96.8 | 31 / 35 | 7454 |
| 6 | 1 | 72.9 | 93.7 | 29 / 35 | 6520 |
| 7 | 1 | 74.9 | 98.4 | 32 / 35 | 7571 |
| 8 | 1 | 73.9 | 96.5 | 30 / 35 | 7318 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 59 | 97% |
| alpha.RainingFire 1.0 | 52 | 94% |
| bvh.micro.Freya 0.3 | 47 | 98% |
| mz.Cork 0.1 | 45 | 98% |
| m3thos.Eva02 0.7.1 | 25 | 96% |
| bvh.mini.Fenrir 0.39 | 23 | 96% |

Hadur died in 38 of 280 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 11 | 29% | 60 |
| bzdp.Pansy 2.1 | 7 | 18% | 52 |
| bvh.micro.Freya 0.3 | 7 | 18% | 38 |
| m3thos.Eva02 0.7.1 | 5 | 13% | 41 |
| mz.Cork 0.1 | 4 | 11% | 48 |
| bvh.mini.Fenrir 0.39 | 3 | 8% | 20 |
| sample.MyFirstRobot 1.0 | 1 | 3% | 4 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 185772 melee ticks, 57496 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 60509 sent, 54539 reached their opponent, 11809 virtual hits (21.7% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 556 over 8 battles (69.5 per battle, most in one battle 84). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 91.3 | 230 / 280 | 1.78 | 20.9% | 52969 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.9% | 230 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.0 | 10.4% | 12 |
| germ.TheMind .2 | 3.4 | 10.2% | 7 |
| EBBU.Sim2 1.02 | 4.9 | 9.3% | 3 |
| agrach.Dalek 1.0 | 5.8 | 9.0% | 5 |
| stelo.UntouchableNano 1.3 | 6.4 | 8.4% | 10 |
| lmk.ACPFinal 0.1 | 6.8 | 8.5% | 3 |
| mb.Beast 0.1 | 7.0 | 8.1% | 5 |
| mn.nano.perceptual.Impact 1.3.0 | 7.1 | 8.2% | 2 |
| skm.Ryubot 1.0 | 9.8 | 6.9% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 91.7 | 28 / 35 | 6380 |
| 2 | 1 | 69.4 | 88.6 | 28 / 35 | 6209 |
| 3 | 1 | 70.6 | 93.7 | 30 / 35 | 6288 |
| 4 | 1 | 71.5 | 92.4 | 30 / 35 | 7214 |
| 5 | 1 | 71.5 | 95.2 | 29 / 35 | 6861 |
| 6 | 1 | 71.1 | 92.4 | 31 / 35 | 6806 |
| 7 | 1 | 69.4 | 86.3 | 27 / 35 | 6561 |
| 8 | 1 | 70.1 | 90.5 | 27 / 35 | 6650 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 35 | 97% |
| EBBU.Sim2 1.02 | 35 | 100% |
| stelo.UntouchableNano 1.3 | 35 | 94% |
| com.syncleus.robocode.Dreadnaught 0.1 | 34 | 88% |
| agrach.Dalek 1.0 | 31 | 97% |
| mb.Beast 0.1 | 27 | 96% |
| lmk.ACPFinal 0.1 | 26 | 96% |
| skm.Ryubot 1.0 | 14 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 400. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 29% | 21 |
| com.syncleus.robocode.Dreadnaught 0.1 | 12 | 24% | 48 |
| stelo.UntouchableNano 1.3 | 6 | 12% | 39 |
| mb.Beast 0.1 | 5 | 10% | 32 |
| lmk.ACPFinal 0.1 | 5 | 10% | 26 |
| agrach.Dalek 1.0 | 3 | 6% | 50 |
| germ.TheMind .2 | 3 | 6% | 30 |
| EBBU.Sim2 1.02 | 2 | 4% | 31 |
| skm.Ryubot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 125852 melee ticks, 29813 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 51 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 40384 sent, 34622 reached their opponent, 10609 virtual hits (30.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 510 over 8 battles (63.8 per battle, most in one battle 77). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.5 | 204 / 280 | 1.67 | 21.0% | 49234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 21.0% | 204 |
| justin.Mallais 14.0 | 2.0 | 15.3% | 54 |
| bvh.mini.Freya 0.55 | 3.3 | 12.4% | 5 |
| bts.mega.Gnarly 1.4 | 3.9 | 11.1% | 8 |
| kdf.KoulDestroyer 1.0 | 5.4 | 9.5% | 4 |
| cs.Wren 1.0 | 5.5 | 9.7% | 4 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.4 | 6.4% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.6 | 6.6% | 0 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.5% | 0 |
| bzdp.BoxCar 2.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.6 | 28 / 35 | 6631 |
| 2 | 1 | 69.6 | 86.3 | 23 / 35 | 5719 |
| 3 | 1 | 72.6 | 94.9 | 27 / 35 | 6421 |
| 4 | 1 | 69.6 | 87.3 | 21 / 35 | 5680 |
| 5 | 1 | 71.6 | 92.7 | 24 / 35 | 6207 |
| 6 | 1 | 73.0 | 97.1 | 28 / 35 | 6479 |
| 7 | 1 | 71.2 | 91.7 | 25 / 35 | 5879 |
| 8 | 1 | 72.4 | 95.6 | 28 / 35 | 6218 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 115 | 80% |
| bvh.mini.Freya 0.55 | 39 | 95% |
| bts.mega.Gnarly 1.4 | 35 | 94% |
| kdf.KoulDestroyer 1.0 | 18 | 100% |
| cs.Wren 1.0 | 16 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 7 | 86% |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 36 | 47% | 125 |
| bts.mega.Gnarly 1.4 | 12 | 16% | 53 |
| kdf.KoulDestroyer 1.0 | 12 | 16% | 25 |
| bvh.mini.Freya 0.55 | 10 | 13% | 36 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 5% | 14 |
| cs.Wren 1.0 | 1 | 1% | 18 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 6 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 179048 melee ticks, 59481 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 55602 sent, 49012 reached their opponent, 10684 virtual hits (21.8% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27mcdwwqsq against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 562 over 8 battles (70.3 per battle, most in one battle 90). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.1 | 223 / 280 | 1.48 | 24.4% | 54159 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 24.4% | 223 |
| bvh.fry.Freya 0.82 | 2.0 | 16.3% | 20 |
| az.Ololobot 0.2.4 | 3.0 | 13.5% | 31 |
| winamp32.micro.MicroMacro 1.0 | 4.6 | 9.6% | 1 |
| gimp.GimpBot 0.1 | 5.0 | 8.8% | 3 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.2% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.3% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.2% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 97.1 | 30 / 35 | 7097 |
| 2 | 1 | 71.8 | 91.1 | 26 / 35 | 6487 |
| 3 | 1 | 72.9 | 93.6 | 31 / 35 | 6720 |
| 4 | 1 | 71.1 | 88.9 | 23 / 35 | 6307 |
| 5 | 1 | 73.1 | 95.4 | 29 / 35 | 6907 |
| 6 | 1 | 73.6 | 96.4 | 30 / 35 | 7102 |
| 7 | 1 | 72.9 | 95.4 | 27 / 35 | 6772 |
| 8 | 1 | 72.7 | 94.6 | 27 / 35 | 6767 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 123 | 92% |
| az.Ololobot 0.2.4 | 95 | 83% |
| winamp32.micro.MicroMacro 1.0 | 12 | 100% |
| gimp.GimpBot 0.1 | 10 | 90% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 3 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 0% |

Hadur died in 58 of 280 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 28 | 48% | 87 |
| az.Ololobot 0.2.4 | 21 | 36% | 121 |
| gimp.GimpBot 0.1 | 3 | 5% | 22 |
| winamp32.micro.MicroMacro 1.0 | 2 | 3% | 25 |
| apollokidd.ApolloKidd 0.9 | 2 | 3% | 12 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 5 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 192523 melee ticks, 101120 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 93 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 93 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 54652 sent, 49109 reached their opponent, 9585 virtual hits (19.5% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 542 over 8 battles (67.8 per battle, most in one battle 86). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.3 | 222 / 280 | 1.51 | 22.3% | 52912 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.3% | 222 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.3% | 24 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.1% | 16 |
| mz.AntiGrav 1.0 | 4.8 | 10.3% | 4 |
| Polkwane.SmashMelee 1.0 | 4.9 | 10.3% | 5 |
| stelo.Randomness 1.0 | 5.9 | 9.4% | 8 |
| alpha.BlackIce 1.0 | 6.5 | 8.5% | 0 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.6% | 0 |
| sample.Corners 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.3 | 28 / 35 | 6757 |
| 2 | 1 | 72.7 | 93.3 | 28 / 35 | 6358 |
| 3 | 1 | 74.1 | 97.1 | 28 / 35 | 7064 |
| 4 | 1 | 73.7 | 96.2 | 26 / 35 | 6916 |
| 5 | 1 | 73.3 | 95.6 | 30 / 35 | 6332 |
| 6 | 1 | 72.7 | 93.7 | 28 / 35 | 6640 |
| 7 | 1 | 72.4 | 92.4 | 26 / 35 | 6357 |
| 8 | 1 | 72.7 | 92.7 | 28 / 35 | 6488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 104 | 90% |
| kano.gamma.KanoGamma 1.8 | 62 | 85% |
| mz.AntiGrav 1.0 | 24 | 88% |
| stelo.Randomness 1.0 | 24 | 71% |
| Polkwane.SmashMelee 1.0 | 21 | 95% |
| alpha.BlackIce 1.0 | 11 | 100% |
| amk.superstrike.SuperStrike 0.3 | 5 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 876. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 20 | 34% | 81 |
| kano.gamma.KanoGamma 1.8 | 14 | 24% | 73 |
| stelo.Randomness 1.0 | 7 | 12% | 35 |
| Polkwane.SmashMelee 1.0 | 4 | 7% | 30 |
| mz.AntiGrav 1.0 | 4 | 7% | 25 |
| amk.superstrike.SuperStrike 0.3 | 4 | 7% | 15 |
| alpha.BlackIce 1.0 | 4 | 7% | 14 |
| testantiswapgun.AntiSwap 1.0 | 1 | 2% | 3 |
| sample.Corners 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 193643 melee ticks, 60806 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 82 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60120 sent, 53981 reached their opponent, 11364 virtual hits (21.1% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.7 | 193 / 280 | 1.75 | 20.4% | 44643 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 20.4% | 193 |
| eem.EvBotNG v12.8 | 2.0 | 15.0% | 52 |
| ary.Swarm 1.1 | 3.5 | 12.6% | 8 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.1% | 17 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 11.0% | 7 |
| shrub.Silver v048 | 6.1 | 8.8% | 3 |
| zyx.nano.Ant 1.1 | 6.9 | 7.4% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.5% | 0 |
| jsal.Jsalbot 1.0 | 8.6 | 4.8% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.4 | 25 / 35 | 5643 |
| 2 | 1 | 72.0 | 92.1 | 27 / 35 | 5953 |
| 3 | 1 | 71.7 | 93.3 | 26 / 35 | 5643 |
| 4 | 1 | 71.5 | 94.6 | 24 / 35 | 5568 |
| 5 | 1 | 69.9 | 87.0 | 19 / 35 | 5439 |
| 6 | 1 | 70.9 | 90.8 | 23 / 35 | 5640 |
| 7 | 1 | 70.8 | 91.7 | 22 / 35 | 5557 |
| 8 | 1 | 71.2 | 91.7 | 27 / 35 | 5200 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 117 | 81% |
| lessonz.robocode.Oz 0.5.0 | 46 | 87% |
| ary.Swarm 1.1 | 30 | 97% |
| simonton.nano.MeleeSeed 1.8 | 23 | 96% |
| shrub.Silver v048 | 6 | 67% |
| stelo.Mirror 1.1 | 2 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 36 | 41% | 127 |
| lessonz.robocode.Oz 0.5.0 | 19 | 22% | 43 |
| ary.Swarm 1.1 | 16 | 18% | 49 |
| simonton.nano.MeleeSeed 1.8 | 9 | 10% | 32 |
| shrub.Silver v048 | 4 | 5% | 11 |
| jsal.Jsalbot 1.0 | 2 | 2% | 5 |
| zyx.nano.Ant 1.1 | 1 | 1% | 4 |
| stelo.Mirror 1.1 | 0 | 0% | 7 |
| acogdev.alpha 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 197801 melee ticks, 90650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 61206 sent, 54947 reached their opponent, 8683 virtual hits (15.8% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 656 over 8 battles (82.0 per battle, most in one battle 110). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 96.9 | 250 / 280 | 1.28 | 23.5% | 62663 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.5% | 250 |
| wompi.Wallaby 5.1 | 2.1 | 14.4% | 17 |
| maribo.mini.MiniQuester 0.1 | 2.9 | 13.3% | 7 |
| ara.Shera 0.88 | 4.0 | 11.4% | 6 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.6% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.0% | 0 |
| maribo.IotaCT 1.1 | 7.8 | 5.7% | 0 |
| mme.NikeEnhanced 2.0 | 8.3 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 97.8 | 31 / 35 | 7978 |
| 2 | 1 | 74.2 | 97.5 | 31 / 35 | 7750 |
| 3 | 1 | 73.7 | 94.6 | 31 / 35 | 7512 |
| 4 | 1 | 73.8 | 96.8 | 31 / 35 | 7632 |
| 5 | 1 | 75.2 | 99.4 | 33 / 35 | 8260 |
| 6 | 1 | 75.0 | 97.8 | 33 / 35 | 8178 |
| 7 | 1 | 73.5 | 94.9 | 30 / 35 | 7342 |
| 8 | 1 | 74.6 | 96.8 | 30 / 35 | 8011 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 144 | 98% |
| maribo.mini.MiniQuester 0.1 | 87 | 95% |
| ara.Shera 0.88 | 16 | 81% |
| dsw.StaticD 1.0 | 7 | 100% |
| amz.NanoClone 1.41 | 4 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 30 of 280 rounds, at a mean tick of 847. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 11 | 37% | 40 |
| maribo.mini.MiniQuester 0.1 | 9 | 30% | 83 |
| wompi.Wallaby 5.1 | 7 | 23% | 127 |
| stelo.MirrorMicro 1.0 | 1 | 3% | 7 |
| amz.NanoClone 1.41 | 1 | 3% | 5 |
| maribo.IotaCT 1.1 | 1 | 3% | 4 |
| dsw.StaticD 1.0 | 0 | 0% | 7 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 6 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 195479 melee ticks, 70540 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 7.

Targeting waves (266 rounds): 60132 sent, 54160 reached their opponent, 12338 virtual hits (22.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 427 over 8 battles (53.4 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 83.0 | 89 / 280 | 2.53 | 17.8% | 42194 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.7% | 157 |
| hadur117.Hadur 3.27mcdwwqsq | 2.0 | 17.8% | 89 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.5% | 23 |
| dummy.micro.Sparrow 2.5 | 4.4 | 10.8% | 3 |
| wcsv.melee.EngineerMelee 0.1 | 4.6 | 10.7% | 3 |
| Krabb.akim2.Akim2 1.1b | 5.6 | 9.7% | 3 |
| jab.DiamondStealer 5 | 7.4 | 7.6% | 1 |
| mz.NanoGod 2.02 | 7.6 | 7.5% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.1 | 81.6 | 12 / 35 | 5070 |
| 2 | 2 | 68.9 | 83.2 | 11 / 35 | 5332 |
| 3 | 2 | 68.2 | 82.5 | 9 / 35 | 5199 |
| 4 | 2 | 69.9 | 85.7 | 14 / 35 | 5604 |
| 5 | 2 | 67.6 | 80.0 | 8 / 35 | 5204 |
| 6 | 2 | 69.1 | 84.4 | 14 / 35 | 5249 |
| 7 | 2 | 69.4 | 83.8 | 14 / 35 | 5298 |
| 8 | 2 | 68.1 | 82.5 | 7 / 35 | 5238 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 115 | 38% |
| brainfade.melee.Dusk 0.44 | 37 | 78% |
| wcsv.melee.EngineerMelee 0.1 | 7 | 100% |
| dummy.micro.Sparrow 2.5 | 5 | 100% |
| mz.NanoGod 2.02 | 2 | 50% |
| jab.DiamondStealer 5 | 2 | 100% |
| Krabb.akim2.Akim2 1.1b | 2 | 50% |

Hadur died in 191 of 280 rounds, at a mean tick of 1430. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 123 | 64% | 174 |
| brainfade.melee.Dusk 0.44 | 31 | 16% | 59 |
| wcsv.melee.EngineerMelee 0.1 | 13 | 7% | 17 |
| dummy.micro.Sparrow 2.5 | 10 | 5% | 13 |
| jab.DiamondStealer 5 | 5 | 3% | 6 |
| Krabb.akim2.Akim2 1.1b | 5 | 3% | 6 |
| mz.NanoGod 2.02 | 4 | 2% | 5 |

Posture (Hadur's M records, 267 rounds): 199415 melee ticks, 201766 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60510 sent, 54066 reached their opponent, 9556 virtual hits (17.7% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 882 over 8 battles (110.3 per battle, most in one battle 136). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 96.0 | 230 / 280 | 1.36 | 23.0% | 58420 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 23.0% | 230 |
| tzu.TheArtOfWar 1.2 | 2.3 | 14.5% | 17 |
| stelo.Liblix 0.3.1 | 2.8 | 14.7% | 31 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.1 | 9.9% | 0 |
| stf.PanzerGeneral 0.1 | 6.1 | 7.4% | 0 |
| disan.Chair 2.2.0 | 6.3 | 7.2% | 1 |
| jwirde.Gort 2.0 | 6.6 | 7.0% | 1 |
| wompi.Quokka 1.6 | 6.9 | 6.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.5 | 30 / 35 | 7078 |
| 2 | 1 | 73.8 | 97.1 | 29 / 35 | 7316 |
| 3 | 1 | 73.7 | 95.6 | 27 / 35 | 7373 |
| 4 | 1 | 72.9 | 92.7 | 27 / 35 | 7047 |
| 5 | 1 | 73.8 | 96.5 | 29 / 35 | 7334 |
| 6 | 1 | 73.7 | 96.5 | 28 / 35 | 7137 |
| 7 | 1 | 73.5 | 94.6 | 28 / 35 | 7294 |
| 8 | 1 | 74.7 | 98.1 | 32 / 35 | 7841 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 113 | 89% |
| tzu.TheArtOfWar 1.2 | 109 | 91% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 17 | 100% |
| stf.PanzerGeneral 0.1 | 5 | 100% |
| disan.Chair 2.2.0 | 3 | 100% |
| wompi.Quokka 1.6 | 3 | 100% |
| jwirde.Gort 2.0 | 2 | 50% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 18 | 36% | 124 |
| tzu.TheArtOfWar 1.2 | 18 | 36% | 95 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 14% | 26 |
| jwirde.Gort 2.0 | 3 | 6% | 7 |
| stf.PanzerGeneral 0.1 | 2 | 4% | 10 |
| wompi.Quokka 1.6 | 1 | 2% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 4 |
| disan.Chair 2.2.0 | 0 | 0% | 8 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 193959 melee ticks, 66628 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 5.

Targeting waves (265 rounds): 63120 sent, 57192 reached their opponent, 12545 virtual hits (21.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 647 over 8 battles (80.9 per battle, most in one battle 95). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.2 | 198 / 280 | 1.52 | 22.4% | 55337 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 22.4% | 198 |
| jje.BagPuss 1.2 | 2.0 | 12.4% | 13 |
| eem.IWillFireNoBullet v2.8 | 4.1 | 10.5% | 56 |
| myl.nano.Graviton 1.10 | 4.4 | 10.6% | 4 |
| sul.Lunar 1.1 | 4.4 | 10.0% | 4 |
| pez.mini.ChironexFleckeri 0.5 | 5.6 | 9.2% | 5 |
| hvilela.HVilela 0.9 | 7.1 | 8.3% | 0 |
| fm.claire 1.7 | 7.4 | 8.0% | 1 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 0 |
| abud.ThirdRobo 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 91.1 | 20 / 35 | 6582 |
| 2 | 1 | 73.5 | 96.5 | 27 / 35 | 7105 |
| 3 | 1 | 72.7 | 95.9 | 23 / 35 | 6796 |
| 4 | 1 | 72.7 | 92.7 | 24 / 35 | 6931 |
| 5 | 1 | 73.3 | 95.6 | 27 / 35 | 6949 |
| 6 | 1 | 72.9 | 93.0 | 25 / 35 | 7123 |
| 7 | 1 | 73.1 | 95.9 | 26 / 35 | 6921 |
| 8 | 1 | 72.9 | 93.0 | 26 / 35 | 6930 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 100 | 58% |
| jje.BagPuss 1.2 | 59 | 88% |
| pez.mini.ChironexFleckeri 0.5 | 35 | 91% |
| myl.nano.Graviton 1.10 | 30 | 93% |
| sul.Lunar 1.1 | 18 | 94% |
| fm.claire 1.7 | 5 | 100% |
| wit.Deep7 2.0 | 3 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 1484. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 41 | 48% | 0 |
| jje.BagPuss 1.2 | 15 | 18% | 90 |
| fm.claire 1.7 | 7 | 8% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 7% | 45 |
| myl.nano.Graviton 1.10 | 6 | 7% | 41 |
| sul.Lunar 1.1 | 5 | 6% | 46 |
| hvilela.HVilela 0.9 | 3 | 4% | 16 |
| wit.Deep7 2.0 | 1 | 1% | 10 |
| abud.ThirdRobo 1.0 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 224135 melee ticks, 103785 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 4.

Targeting waves (264 rounds): 69413 sent, 63490 reached their opponent, 10863 virtual hits (17.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27mcdwwqsq against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 386 over 8 battles (48.3 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.5 | 133 / 280 | 2.12 | 18.6% | 42321 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdwwqsq | 1.0 | 18.6% | 133 |
| kc.mini.Mirage 0.2 | 2.4 | 16.2% | 64 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 15.8% | 70 |
| mz.MicroSheep 1.0 | 4.1 | 10.3% | 4 |
| cx.Princess 1.0 | 5.3 | 9.4% | 6 |
| sadoner.killer 0.2 | 5.6 | 9.0% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.3% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.7% | 0 |
| kurios.DOSexe .9a | 9.0 | 5.1% | 1 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 88.9 | 15 / 35 | 5087 |
| 2 | 1 | 70.7 | 92.1 | 22 / 35 | 5873 |
| 3 | 1 | 68.5 | 84.4 | 16 / 35 | 5286 |
| 4 | 1 | 68.5 | 87.3 | 15 / 35 | 5272 |
| 5 | 1 | 68.6 | 86.0 | 15 / 35 | 5375 |
| 6 | 1 | 69.2 | 88.9 | 19 / 35 | 5097 |
| 7 | 1 | 69.1 | 86.7 | 19 / 35 | 5335 |
| 8 | 1 | 67.7 | 86.0 | 12 / 35 | 4996 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 100 | 76% |
| rsalesc.melee.Medina 0.4.5 | 65 | 55% |
| mz.MicroSheep 1.0 | 11 | 82% |
| cx.Princess 1.0 | 9 | 89% |
| arthord.NanoSatanMelee Beta | 3 | 67% |
| sadoner.killer 0.2 | 2 | 100% |
| kurios.DOSexe .9a | 1 | 0% |

Hadur died in 147 of 280 rounds, at a mean tick of 990. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 66 | 45% | 131 |
| rsalesc.melee.Medina 0.4.5 | 50 | 34% | 94 |
| mz.MicroSheep 1.0 | 10 | 7% | 16 |
| sadoner.killer 0.2 | 9 | 6% | 16 |
| arthord.NanoSatanMelee Beta | 5 | 3% | 7 |
| kurios.DOSexe .9a | 4 | 3% | 6 |
| cx.Princess 1.0 | 3 | 2% | 9 |

Posture (Hadur's M records, 267 rounds): 198512 melee ticks, 118637 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55592 sent, 49333 reached their opponent, 7965 virtual hits (16.1% of those reached).

