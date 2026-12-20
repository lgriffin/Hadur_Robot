# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 90.5 | 154 / 280 | 1.86 | 19.4% | 46094 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.1 | 19.4% | 154 |
| voidious.Diamond 1.8.28 | 1.9 | 18.4% | 98 |
| sgp.JollyNinja 3.53 | 3.9 | 11.1% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.4 | 10.8% | 2 |
| lorneswork.Predator 1.0 | 4.9 | 10.2% | 3 |
| mz.MicroGodMelee 1 | 4.9 | 10.0% | 8 |
| adt.Ar2 1.0 | 7.0 | 7.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.1% | 1 |
| skm.butterfly 1.0 | 8.8 | 4.5% | 1 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.7 | 19 / 35 | 6030 |
| 2 | 1 | 70.3 | 89.8 | 20 / 35 | 5707 |
| 3 | 1 | 70.0 | 90.2 | 21 / 35 | 5870 |
| 4 | 1 | 69.8 | 89.2 | 20 / 35 | 5936 |
| 5 | 2 | 69.4 | 91.4 | 15 / 35 | 5297 |
| 6 | 1 | 69.4 | 90.2 | 20 / 35 | 5420 |
| 7 | 1 | 70.2 | 90.8 | 20 / 35 | 5947 |
| 8 | 1 | 70.4 | 90.5 | 19 / 35 | 5887 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 158 | 63% |
| sgp.JollyNinja 3.53 | 33 | 76% |
| mz.MicroGodMelee 1 | 13 | 69% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 90% |
| lorneswork.Predator 1.0 | 10 | 80% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 128 of 280 rounds, at a mean tick of 1266. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 72 | 56% | 179 |
| sgp.JollyNinja 3.53 | 19 | 15% | 33 |
| simonton.nano.WeekendObsession_Melee 1.0 | 12 | 9% | 22 |
| lorneswork.Predator 1.0 | 8 | 6% | 14 |
| adt.Ar2 1.0 | 8 | 6% | 9 |
| mz.MicroGodMelee 1 | 5 | 4% | 17 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 4 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 185759 melee ticks, 315396 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 96 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58194 sent, 51545 reached their opponent, 9751 virtual hits (18.9% of those reached).

## Failed battles

None; every battle finished.

Retried and then finished: melee seed 3 (2 attempts).

## Melee bench: F02

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 86.8 | 154 / 280 | 2.19 | 19.2% | 42980 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.2% | 154 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.3% | 58 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 13.7% | 30 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.1% | 14 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.7% | 1 |
| Noran.BitchingElk 0.054 | 7.1 | 7.6% | 15 |
| sch.Simone 0.3d | 7.1 | 7.4% | 3 |
| stelo.PatternRobot 1.0 | 9.1 | 5.1% | 4 |
| fullsail.SweetTea 1.1 | 9.9 | 3.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.5 | 19 / 35 | 5264 |
| 2 | 1 | 70.1 | 91.4 | 17 / 35 | 5532 |
| 3 | 1 | 68.0 | 82.2 | 16 / 35 | 5200 |
| 4 | 1 | 68.0 | 82.2 | 19 / 35 | 5137 |
| 5 | 1 | 68.7 | 85.1 | 21 / 35 | 5083 |
| 6 | 1 | 70.7 | 89.2 | 23 / 35 | 6030 |
| 7 | 1 | 68.7 | 87.3 | 17 / 35 | 4952 |
| 8 | 1 | 70.3 | 87.6 | 22 / 35 | 5782 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 73 | 78% |
| pulsar.PulsarMax 0.8.9 | 56 | 59% |
| com.cohesiva.robocode.ManOwaR 1.0 | 22 | 82% |
| Noran.BitchingElk 0.054 | 20 | 55% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 100% |
| sch.Simone 0.3d | 14 | 93% |
| fnc.bandit.Bandit 5.2.0 | 5 | 80% |
| fullsail.SweetTea 1.1 | 1 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 128 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 43 | 34% | 81 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 30 | 23% | 89 |
| com.cohesiva.robocode.ManOwaR 1.0 | 12 | 9% | 30 |
| Noran.BitchingElk 0.054 | 12 | 9% | 24 |
| lrem.micro.SpikeSoldier 0.4 | 8 | 6% | 18 |
| sch.Simone 0.3d | 7 | 5% | 15 |
| fnc.bandit.Bandit 5.2.0 | 6 | 5% | 9 |
| stelo.PatternRobot 1.0 | 6 | 5% | 7 |
| fullsail.SweetTea 1.1 | 3 | 2% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 213197 melee ticks, 65144 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 90 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 73619 sent, 67282 reached their opponent, 10826 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.5 | 241 / 280 | 1.49 | 21.7% | 55179 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.7% | 241 |
| radnor.DoctorBob 1.42 | 2.3 | 13.5% | 11 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.6% | 10 |
| vuen.Cake 2.51 | 3.5 | 12.9% | 17 |
| urdos.URDOS 1.3 | 5.1 | 9.2% | 1 |
| adt.Ar1 2.1 | 6.4 | 7.3% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.3 | 6.4% | 0 |
| oa.weak.FlyMk1 0.1 | 7.4 | 6.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 97.1 | 33 / 35 | 6943 |
| 2 | 1 | 72.4 | 93.3 | 30 / 35 | 7054 |
| 3 | 1 | 72.4 | 94.6 | 31 / 35 | 6950 |
| 4 | 1 | 71.4 | 92.7 | 28 / 35 | 6649 |
| 5 | 1 | 71.6 | 92.7 | 27 / 35 | 6961 |
| 6 | 1 | 72.9 | 95.9 | 29 / 35 | 7458 |
| 7 | 1 | 70.8 | 90.8 | 29 / 35 | 6269 |
| 8 | 1 | 73.4 | 99.0 | 34 / 35 | 6895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 97 | 92% |
| radnor.DoctorBob 1.42 | 89 | 100% |
| kawigi.nano.Lib 1.0 | 48 | 100% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| urdos.URDOS 1.3 | 5 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 631. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 11 | 28% | 109 |
| radnor.DoctorBob 1.42 | 10 | 26% | 70 |
| kawigi.nano.Lib 1.0 | 8 | 21% | 54 |
| adt.Ar1 2.1 | 4 | 10% | 8 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 8% | 4 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 11 |
| urdos.URDOS 1.3 | 1 | 3% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 3% | 6 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 265 rounds): 165374 melee ticks, 55727 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 48944 sent, 42633 reached their opponent, 10763 virtual hits (25.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 196 over 8 battles (24.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.6 | 87 / 280 | 2.03 | 18.9% | 48638 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.6% | 181 |
| hadur117.Hadur 3.26mtg | 2.0 | 18.9% | 87 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 11 |
| TNT.TNT 0.99.1 | 4.0 | 10.7% | 4 |
| josago.Jorgito 0.16 | 5.1 | 8.7% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.4% | 1 |
| tj.zombie1n 1.0.1 | 6.9 | 6.5% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.3% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.7% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.5 | 88.3 | 12 / 35 | 6290 |
| 2 | 2 | 71.1 | 90.8 | 12 / 35 | 6545 |
| 3 | 2 | 69.4 | 87.6 | 11 / 35 | 5940 |
| 4 | 2 | 68.9 | 86.7 | 8 / 35 | 5757 |
| 5 | 2 | 69.6 | 88.9 | 9 / 35 | 5707 |
| 6 | 2 | 69.7 | 87.9 | 8 / 35 | 5959 |
| 7 | 2 | 69.9 | 88.3 | 12 / 35 | 6045 |
| 8 | 2 | 70.6 | 90.5 | 15 / 35 | 6395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 167 | 30% |
| apc.LeeroyJenkins2 1.0 | 31 | 77% |
| TNT.TNT 0.99.1 | 13 | 77% |
| josago.Jorgito 0.16 | 3 | 67% |
| css.Delitioner 0.11 | 2 | 50% |

Hadur died in 198 of 280 rounds, at a mean tick of 2222. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 139 | 70% | 194 |
| apc.LeeroyJenkins2 1.0 | 30 | 15% | 50 |
| TNT.TNT 0.99.1 | 14 | 7% | 22 |
| josago.Jorgito 0.16 | 6 | 3% | 8 |
| css.Delitioner 0.11 | 4 | 2% | 6 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 249206 melee ticks, 335814 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 59 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74586 sent, 68133 reached their opponent, 9471 virtual hits (13.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 79.4 | 67 / 280 | 2.86 | 15.9% | 34392 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.7% | 117 |
| justin.DemonicRage 3.4 | 2.0 | 16.9% | 74 |
| hadur117.Hadur 3.26mtg | 2.8 | 15.9% | 67 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 16 |
| axeBots.HataMoto 3.09 | 5.3 | 9.1% | 6 |
| ms.Ares 0.19 | 5.8 | 9.1% | 1 |
| supersample.SuperBoxBot 1.0 | 7.1 | 6.0% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.9 | 82.9 | 11 / 35 | 4494 |
| 2 | 3 | 66.8 | 84.8 | 9 / 35 | 4351 |
| 3 | 3 | 63.7 | 78.1 | 5 / 35 | 3864 |
| 4 | 3 | 64.6 | 77.5 | 6 / 35 | 4303 |
| 5 | 1 | 68.8 | 86.3 | 15 / 35 | 5098 |
| 6 | 3 | 63.4 | 74.9 | 8 / 35 | 3748 |
| 7 | 3 | 63.9 | 74.9 | 4 / 35 | 4226 |
| 8 | 3 | 64.7 | 75.6 | 9 / 35 | 4308 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 52 | 50% |
| cb.fire.Firestarter 2.0f | 47 | 36% |
| wompi.Numbat 2.1 | 22 | 86% |
| axeBots.HataMoto 3.09 | 3 | 33% |
| ms.Ares 0.19 | 3 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 213 of 280 rounds, at a mean tick of 996. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 87 | 41% | 109 |
| cb.fire.Firestarter 2.0f | 67 | 31% | 88 |
| wompi.Numbat 2.1 | 34 | 16% | 51 |
| ms.Ares 0.19 | 9 | 4% | 13 |
| axeBots.HataMoto 3.09 | 9 | 4% | 11 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 4 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 3 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 200291 melee ticks, 103710 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 66 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60087 sent, 53446 reached their opponent, 8455 virtual hits (15.8% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.7 | 201 / 280 | 1.74 | 20.7% | 46268 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.7% | 201 |
| jekl.StoneGhost 0.7 | 2.4 | 14.0% | 24 |
| origin.SleepSiphon 1.7b | 2.8 | 14.0% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 12.0% | 15 |
| mld.Wisdom 1.0 | 4.9 | 10.6% | 1 |
| gg.Wolverine 2.0 | 6.1 | 8.1% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.5% | 4 |
| spinnercat.Omen 1.0 | 8.3 | 5.7% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 84.1 | 20 / 35 | 5519 |
| 2 | 1 | 71.4 | 92.1 | 25 / 35 | 5918 |
| 3 | 1 | 71.2 | 90.5 | 23 / 35 | 5862 |
| 4 | 1 | 72.3 | 95.2 | 26 / 35 | 5906 |
| 5 | 1 | 70.2 | 89.2 | 23 / 35 | 5398 |
| 6 | 1 | 72.0 | 94.3 | 28 / 35 | 5831 |
| 7 | 1 | 72.5 | 95.2 | 29 / 35 | 6086 |
| 8 | 1 | 71.6 | 93.3 | 27 / 35 | 5748 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 83 | 88% |
| origin.SleepSiphon 1.7b | 79 | 87% |
| pe.minimelee.SandboxMiniMelee 1.1 | 33 | 82% |
| gg.Wolverine 2.0 | 13 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 100% |
| mld.Wisdom 1.0 | 7 | 100% |
| DBall.NUKE 0.1 | 4 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 793. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 27 | 34% | 83 |
| jekl.StoneGhost 0.7 | 23 | 29% | 80 |
| pe.minimelee.SandboxMiniMelee 1.1 | 11 | 14% | 50 |
| mld.Wisdom 1.0 | 8 | 10% | 30 |
| gg.Wolverine 2.0 | 7 | 9% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 4% | 14 |
| DBall.NUKE 0.1 | 1 | 1% | 5 |
| sample.Fire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 192888 melee ticks, 69931 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58657 sent, 52198 reached their opponent, 10991 virtual hits (21.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 179 over 8 battles (22.4 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.3 | 196 / 280 | 1.42 | 22.2% | 57079 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 22.2% | 196 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.5% | 33 |
| rtk.Tachikoma 1.0 | 2.6 | 15.9% | 26 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.0% | 11 |
| franzor.Lizt 1.3.1 | 4.6 | 10.7% | 13 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.2% | 1 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.1 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 94.3 | 25 / 35 | 7554 |
| 2 | 1 | 73.8 | 95.9 | 25 / 35 | 6983 |
| 3 | 1 | 73.6 | 95.2 | 22 / 35 | 6838 |
| 4 | 1 | 74.1 | 95.2 | 24 / 35 | 7114 |
| 5 | 1 | 74.4 | 96.2 | 27 / 35 | 7047 |
| 6 | 1 | 74.5 | 96.5 | 28 / 35 | 7514 |
| 7 | 1 | 74.1 | 96.5 | 26 / 35 | 7305 |
| 8 | 1 | 72.8 | 92.7 | 19 / 35 | 6724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 120 | 82% |
| rsalesc.melee.Monk 0.3.6c | 72 | 69% |
| franzor.Lizt 1.3.1 | 35 | 71% |
| oog.melee.CapuletDroid 1.1 | 24 | 88% |
| exauge.GateKeeper 1.1.121g | 2 | 50% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 1618. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 35 | 42% | 136 |
| rsalesc.melee.Monk 0.3.6c | 29 | 35% | 97 |
| franzor.Lizt 1.3.1 | 10 | 12% | 3 |
| oog.melee.CapuletDroid 1.1 | 7 | 8% | 37 |
| exauge.GateKeeper 1.1.121g | 3 | 4% | 5 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 237433 melee ticks, 213536 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69296 sent, 62960 reached their opponent, 11942 virtual hits (19.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.5 | 216 / 280 | 1.59 | 20.7% | 42371 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.7% | 216 |
| tm.Yuugao 1.0 | 2.1 | 13.4% | 26 |
| shrub.Vapour v159 | 2.9 | 12.1% | 20 |
| Krabb.sliNk.Garm 0.9u | 4.1 | 10.9% | 13 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.4% | 2 |
| m3thos.Eva00 1.1 | 6.4 | 8.3% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.9 | 7.8% | 2 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 7.2% | 0 |
| SHAM.WOW 1.4 | 9.3 | 5.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 94.3 | 25 / 35 | 5091 |
| 2 | 1 | 71.7 | 97.1 | 29 / 35 | 5508 |
| 3 | 1 | 71.0 | 94.0 | 28 / 35 | 5357 |
| 4 | 1 | 71.3 | 92.7 | 27 / 35 | 5771 |
| 5 | 1 | 70.7 | 94.3 | 28 / 35 | 4983 |
| 6 | 1 | 70.6 | 93.3 | 27 / 35 | 5265 |
| 7 | 1 | 69.4 | 88.6 | 24 / 35 | 4984 |
| 8 | 1 | 71.1 | 93.7 | 28 / 35 | 5412 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 86 | 92% |
| shrub.Vapour v159 | 49 | 84% |
| Krabb.sliNk.Garm 0.9u | 48 | 85% |
| com.spp.robocode.MostlyHarmless 010 | 26 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 11 | 100% |
| qualidafial.MajorDick 1.0.1 | 11 | 100% |
| m3thos.Eva00 1.1 | 6 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 824. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 20 | 31% | 71 |
| tm.Yuugao 1.0 | 16 | 25% | 89 |
| Krabb.sliNk.Garm 0.9u | 15 | 23% | 42 |
| com.spp.robocode.MostlyHarmless 010 | 8 | 13% | 39 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 3% | 21 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| m3thos.Eva00 1.1 | 1 | 2% | 10 |
| SHAM.WOW 1.4 | 0 | 0% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 193173 melee ticks, 76011 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61783 sent, 55150 reached their opponent, 9507 virtual hits (17.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 205 over 8 battles (25.6 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 77.8 | 102 / 280 | 3.00 | 16.0% | 30375 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.0 | 18.0% | 126 |
| hadur117.Hadur 3.26mtg | 2.1 | 16.0% | 102 |
| kc.micro.Figment 1.0 | 2.9 | 13.9% | 22 |
| yagami.Tidus 0.11 | 4.3 | 10.6% | 2 |
| mc2.enemy.Original 0.9 | 5.4 | 9.2% | 10 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.7% | 15 |
| dft.Calliope 5.6 | 7.1 | 7.5% | 3 |
| step.nanoPri 1.0 | 7.8 | 5.9% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 81.9 | 14 / 35 | 4018 |
| 2 | 2 | 64.3 | 76.2 | 11 / 35 | 3819 |
| 3 | 3 | 63.3 | 73.0 | 14 / 35 | 3507 |
| 4 | 2 | 65.0 | 79.7 | 11 / 35 | 3680 |
| 5 | 2 | 63.0 | 73.7 | 10 / 35 | 3645 |
| 6 | 2 | 63.9 | 74.9 | 13 / 35 | 3760 |
| 7 | 2 | 66.3 | 82.2 | 15 / 35 | 3999 |
| 8 | 2 | 66.0 | 81.0 | 14 / 35 | 3947 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 74 | 54% |
| kc.micro.Figment 1.0 | 46 | 80% |
| mc2.enemy.Original 0.9 | 9 | 100% |
| yagami.Tidus 0.11 | 8 | 100% |
| pedersen.Grishnakh 1.0 | 7 | 71% |
| dft.Calliope 5.6 | 3 | 67% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 178 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 73 | 41% | 118 |
| kc.micro.Figment 1.0 | 38 | 21% | 67 |
| mc2.enemy.Original 0.9 | 18 | 10% | 27 |
| yagami.Tidus 0.11 | 15 | 8% | 23 |
| pedersen.Grishnakh 1.0 | 14 | 8% | 19 |
| robar.nano.Assertive_Melee 0.2 | 8 | 4% | 8 |
| dft.Calliope 5.6 | 4 | 2% | 10 |
| step.nanoPri 1.0 | 4 | 2% | 4 |
| rdm.Dueler 0.4x | 4 | 2% | 4 |

Posture (Hadur's M records, 267 rounds): 188943 melee ticks, 69397 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61656 sent, 55274 reached their opponent, 7729 virtual hits (14.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 97.4 | 244 / 280 | 1.24 | 21.7% | 49151 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.7% | 244 |
| DTF.Kludgy 1.2b | 2.6 | 14.0% | 16 |
| ne.Chimera 1.2 | 3.0 | 13.2% | 8 |
| ejb.Polaris 1.0.1 | 3.4 | 12.1% | 4 |
| vStar.RAFzilla 2.15 | 5.4 | 9.9% | 5 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.6% | 3 |
| sam.Samspin 1.0 | 7.9 | 5.3% | 0 |
| kurios.DOSexe .9b | 8.1 | 5.0% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.1 | 5.4% | 0 |
| donjezza.Muncho 1.0 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 98.1 | 30 / 35 | 6247 |
| 2 | 1 | 72.4 | 98.4 | 31 / 35 | 5739 |
| 3 | 1 | 72.5 | 97.8 | 31 / 35 | 6232 |
| 4 | 1 | 72.6 | 97.5 | 31 / 35 | 6040 |
| 5 | 1 | 71.8 | 96.2 | 30 / 35 | 5836 |
| 6 | 1 | 73.2 | 98.4 | 30 / 35 | 6523 |
| 7 | 1 | 71.9 | 95.9 | 29 / 35 | 5906 |
| 8 | 1 | 73.0 | 96.8 | 32 / 35 | 6628 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 99 | 88% |
| ejb.Polaris 1.0.1 | 66 | 98% |
| ne.Chimera 1.2 | 54 | 87% |
| tvv.micro.Antares 1.1.1 | 19 | 100% |
| vStar.RAFzilla 2.15 | 18 | 94% |
| kurios.DOSexe .9b | 6 | 100% |
| sam.Samspin 1.0 | 2 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 17 | 46% | 100 |
| ne.Chimera 1.2 | 10 | 27% | 49 |
| ejb.Polaris 1.0.1 | 6 | 16% | 65 |
| vStar.RAFzilla 2.15 | 3 | 8% | 23 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 2 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 17 |
| kurios.DOSexe .9b | 0 | 0% | 13 |
| sam.Samspin 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 188373 melee ticks, 85463 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59309 sent, 52857 reached their opponent, 9205 virtual hits (17.4% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 84.2 | 143 / 280 | 2.42 | 17.7% | 34052 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.3 | 17.7% | 143 |
| rz.Aleph 0.34 | 1.8 | 16.2% | 73 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.2% | 23 |
| djc.DynaBot 0.1.1 | 3.9 | 10.9% | 17 |
| rdt199.Warlord 0.73 | 5.5 | 9.2% | 12 |
| br2.MobyDickBot 1.6 | 5.9 | 8.7% | 7 |
| uji.YellohFellah 1.0 | 7.0 | 8.0% | 6 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.0% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 84.1 | 20 / 35 | 4165 |
| 2 | 1 | 67.2 | 85.4 | 21 / 35 | 4132 |
| 3 | 1 | 67.2 | 84.8 | 19 / 35 | 4324 |
| 4 | 2 | 67.0 | 84.1 | 18 / 35 | 4083 |
| 5 | 1 | 68.3 | 87.6 | 18 / 35 | 4615 |
| 6 | 2 | 64.6 | 77.8 | 12 / 35 | 3956 |
| 7 | 1 | 68.0 | 87.9 | 20 / 35 | 4450 |
| 8 | 1 | 66.1 | 81.9 | 15 / 35 | 4327 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 87 | 78% |
| djc.DynaBot 0.1.1 | 31 | 77% |
| cx.mini.Nimrod 0.55 | 24 | 79% |
| uji.YellohFellah 1.0 | 15 | 93% |
| br2.MobyDickBot 1.6 | 11 | 100% |
| rdt199.Warlord 0.73 | 8 | 75% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 137 of 280 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 61 | 45% | 135 |
| rdt199.Warlord 0.73 | 20 | 15% | 27 |
| cx.mini.Nimrod 0.55 | 19 | 14% | 33 |
| djc.DynaBot 0.1.1 | 18 | 13% | 37 |
| br2.MobyDickBot 1.6 | 5 | 4% | 18 |
| uji.YellohFellah 1.0 | 4 | 3% | 13 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 3% | 8 |
| stelo.MirrorNano 1.3 | 4 | 3% | 5 |
| KiraNL.Chupacabra 0.4 | 2 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 203377 melee ticks, 62129 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65005 sent, 58428 reached their opponent, 7705 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 87.1 | 159 / 280 | 2.16 | 18.3% | 33037 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 18.3% | 159 |
| bts.wiki.RipCurl 0.9b | 2.8 | 13.4% | 32 |
| nat.PallasHawk 1.0 | 3.0 | 13.6% | 45 |
| darkcanuck.Leon 1.01 | 3.3 | 12.8% | 27 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.0% | 9 |
| jrm.Test0 1.0 | 6.3 | 7.9% | 3 |
| cs.sheldor.Talon 1.1 | 6.8 | 7.3% | 1 |
| jp.Perpy 16.0 | 8.4 | 5.8% | 0 |
| jaybot.bots.Oddball 4.0 | 9.1 | 5.5% | 3 |
| stuff.Vlad 0.1 | 9.4 | 5.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 90.8 | 22 / 35 | 4451 |
| 2 | 1 | 68.5 | 90.2 | 23 / 35 | 4051 |
| 3 | 1 | 67.0 | 83.8 | 20 / 35 | 4259 |
| 4 | 1 | 67.6 | 86.3 | 19 / 35 | 4245 |
| 5 | 1 | 68.2 | 87.9 | 20 / 35 | 4142 |
| 6 | 1 | 67.6 | 88.6 | 19 / 35 | 3988 |
| 7 | 1 | 67.7 | 87.0 | 20 / 35 | 4065 |
| 8 | 1 | 65.9 | 82.2 | 16 / 35 | 3836 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 61 | 69% |
| bts.wiki.RipCurl 0.9b | 57 | 75% |
| darkcanuck.Leon 1.01 | 54 | 85% |
| brainfade.melee.Genghis 0.36 | 24 | 75% |
| jaybot.bots.Oddball 4.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 714. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 37 | 31% | 65 |
| nat.PallasHawk 1.0 | 23 | 19% | 67 |
| darkcanuck.Leon 1.01 | 18 | 15% | 77 |
| jrm.Test0 1.0 | 16 | 13% | 19 |
| brainfade.melee.Genghis 0.36 | 15 | 12% | 26 |
| cs.sheldor.Talon 1.1 | 6 | 5% | 9 |
| jaybot.bots.Oddball 4.0 | 4 | 3% | 9 |
| jp.Perpy 16.0 | 2 | 2% | 3 |
| stuff.Vlad 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 173921 melee ticks, 52867 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 59 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57879 sent, 51113 reached their opponent, 7966 virtual hits (15.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 82.7 | 105 / 280 | 2.56 | 16.6% | 34960 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.6 | 16.6% | 105 |
| ags.Glacier 0.2.11 | 1.9 | 16.6% | 51 |
| mn.Combat 3.25.0 | 2.5 | 15.9% | 92 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.9% | 14 |
| shinh.Entangled 0.3 | 4.5 | 11.9% | 16 |
| apc.Colossus2 0.17 | 6.0 | 7.9% | 1 |
| stelo.Wang 1.0 | 7.0 | 6.6% | 1 |
| ayk.WallHugger 1.0 | 8.5 | 4.9% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 83.8 | 13 / 35 | 4222 |
| 2 | 1 | 67.4 | 85.7 | 18 / 35 | 4181 |
| 3 | 3 | 64.7 | 79.7 | 8 / 35 | 4203 |
| 4 | 1 | 68.0 | 85.1 | 15 / 35 | 4973 |
| 5 | 1 | 65.9 | 81.9 | 13 / 35 | 4204 |
| 6 | 2 | 66.2 | 83.5 | 13 / 35 | 4366 |
| 7 | 2 | 66.2 | 82.5 | 13 / 35 | 4414 |
| 8 | 2 | 65.3 | 79.4 | 12 / 35 | 4397 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 63 | 71% |
| mn.Combat 3.25.0 | 54 | 52% |
| shinh.Entangled 0.3 | 19 | 74% |
| gh.micro.Gruweltje 0.7 | 19 | 89% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 60 | 34% | 95 |
| mn.Combat 3.25.0 | 57 | 33% | 88 |
| shinh.Entangled 0.3 | 27 | 15% | 43 |
| gh.micro.Gruweltje 0.7 | 15 | 9% | 33 |
| stelo.Wang 1.0 | 8 | 5% | 10 |
| apc.Colossus2 0.17 | 4 | 2% | 5 |
| maribo.FollowFire 1 | 4 | 2% | 4 |
| ayk.WallHugger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 188016 melee ticks, 64960 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 51 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54218 sent, 47287 reached their opponent, 7252 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26mtg against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.5 | 254 / 280 | 1.28 | 24.8% | 53050 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 24.8% | 254 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 18 |
| Lo_Ian.Gandalf_V4 4.0 | 3.9 | 10.7% | 4 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 10.7% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.4 | 10.4% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 9.4% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.8% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 97.9 | 32 / 35 | 6669 |
| 2 | 1 | 74.2 | 96.8 | 33 / 35 | 7130 |
| 3 | 1 | 73.9 | 97.1 | 33 / 35 | 6883 |
| 4 | 1 | 72.2 | 92.5 | 31 / 35 | 5964 |
| 5 | 1 | 74.5 | 98.6 | 33 / 35 | 7117 |
| 6 | 1 | 73.7 | 98.6 | 32 / 35 | 6462 |
| 7 | 1 | 73.2 | 96.8 | 30 / 35 | 6342 |
| 8 | 1 | 72.8 | 93.6 | 30 / 35 | 6483 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 167 | 95% |
| sheldor.micro.PointInLineRRAL 1.0 | 32 | 100% |
| sanyi.mikrobi.Roberto 1.0 | 26 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 19 | 95% |
| Lo_Ian.Gandalf_V4 4.0 | 12 | 92% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 75% |

Hadur died in 26 of 280 rounds, at a mean tick of 694. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 46% | 153 |
| Lo_Ian.Gandalf_V4 4.0 | 5 | 19% | 17 |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 15% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 8% | 44 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 4% | 31 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 11 |
| pa.Improved 1.0 | 1 | 4% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 161108 melee ticks, 69015 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 46656 sent, 41192 reached their opponent, 10231 virtual hits (24.8% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.4 | 176 / 280 | 2.04 | 19.8% | 44654 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.8% | 176 |
| kawigi.micro.Shiz 1.1 | 2.4 | 13.4% | 18 |
| emp.Yngwie 1.11 | 3.4 | 12.6% | 41 |
| mld.DustBunny 3.8 | 3.5 | 12.5% | 10 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.5% | 12 |
| kawigi.robot.Girl 1.2 | 5.8 | 9.4% | 21 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.7% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.6% | 1 |
| divineomega.TrialBot 0.003 | 9.3 | 4.4% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 85.7 | 19 / 35 | 5405 |
| 2 | 1 | 70.2 | 87.6 | 20 / 35 | 5708 |
| 3 | 1 | 69.1 | 87.0 | 20 / 35 | 5247 |
| 4 | 1 | 70.8 | 92.1 | 27 / 35 | 5358 |
| 5 | 1 | 69.8 | 86.7 | 22 / 35 | 5840 |
| 6 | 1 | 70.2 | 87.0 | 22 / 35 | 5748 |
| 7 | 1 | 70.9 | 90.2 | 24 / 35 | 5851 |
| 8 | 1 | 70.4 | 91.1 | 22 / 35 | 5497 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 75 | 81% |
| kawigi.micro.Shiz 1.1 | 47 | 98% |
| mld.DustBunny 3.8 | 43 | 91% |
| kawigi.robot.Girl 1.2 | 29 | 62% |
| cb.nano.Insomnia 1.0 | 12 | 67% |
| lambdaxy.TBot 0.1 | 2 | 100% |
| divineomega.TrialBot 0.003 | 1 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 37 | 36% | 117 |
| kawigi.robot.Girl 1.2 | 18 | 17% | 24 |
| cb.nano.Insomnia 1.0 | 18 | 17% | 21 |
| kawigi.micro.Shiz 1.1 | 12 | 12% | 34 |
| mld.DustBunny 3.8 | 11 | 11% | 55 |
| lambdaxy.TBot 0.1 | 6 | 6% | 11 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 6 |
| divineomega.TrialBot 0.003 | 0 | 0% | 8 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 208332 melee ticks, 73593 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67514 sent, 61180 reached their opponent, 9713 virtual hits (15.9% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 8 battles (27.9 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.2 | 196 / 280 | 1.80 | 20.7% | 47758 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.7% | 196 |
| gh.Griezel 0.5.2 | 2.1 | 15.7% | 45 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.2% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.0% | 19 |
| bvh.fnr.Fenrir 0.36l | 4.8 | 9.4% | 4 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.4% | 6 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.6% | 2 |
| divineomega.DivineBot 1.9.4.5 | 8.9 | 4.8% | 1 |
| repositorio.NanoStep 1.0 | 9.0 | 4.6% | 0 |
| asd.Cthulhu 1.3 | 9.1 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.7 | 25 / 35 | 5956 |
| 2 | 1 | 71.0 | 90.5 | 24 / 35 | 5896 |
| 3 | 1 | 70.9 | 90.2 | 23 / 35 | 5976 |
| 4 | 1 | 71.4 | 91.1 | 25 / 35 | 5993 |
| 5 | 1 | 72.2 | 93.3 | 27 / 35 | 6138 |
| 6 | 1 | 71.3 | 89.8 | 25 / 35 | 5974 |
| 7 | 1 | 70.2 | 87.6 | 20 / 35 | 5809 |
| 8 | 1 | 71.8 | 93.0 | 27 / 35 | 6016 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 124 | 84% |
| techdude.forest.FlamingForest 1.1 | 38 | 95% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 37 | 97% |
| bvh.fnr.Fenrir 0.36l | 10 | 100% |
| stelo.IntrinsicVolatility 1.4 | 5 | 80% |
| tvv.nano.Polaris 1.2 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 3 | 67% |

Hadur died in 84 of 280 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 32 | 38% | 132 |
| techdude.forest.FlamingForest 1.1 | 16 | 19% | 51 |
| bvh.fnr.Fenrir 0.36l | 13 | 15% | 27 |
| tvv.nano.Polaris 1.2 | 6 | 7% | 7 |
| stelo.IntrinsicVolatility 1.4 | 5 | 6% | 15 |
| asd.Cthulhu 1.3 | 4 | 5% | 5 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3 | 4% | 31 |
| divineomega.DivineBot 1.9.4.5 | 3 | 4% | 7 |
| repositorio.NanoStep 1.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 269 rounds): 235033 melee ticks, 98719 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 49 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 73390 sent, 67018 reached their opponent, 10920 virtual hits (16.3% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 87.0 | 172 / 280 | 2.17 | 20.0% | 49207 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.0% | 172 |
| oog.melee.Mercutio 1.0 | 2.5 | 13.4% | 45 |
| et.Predator 1.8 | 2.9 | 13.1% | 15 |
| cx.BlestPain 1.41 | 3.6 | 12.2% | 36 |
| ahf.NanoAndrew .4 | 5.5 | 9.7% | 8 |
| maribo.melee.BMV 0.1 | 6.0 | 8.8% | 1 |
| nic.Nicator 2.4 | 6.5 | 8.7% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 6.1% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 87.3 | 22 / 35 | 6303 |
| 2 | 1 | 70.3 | 88.3 | 20 / 35 | 5941 |
| 3 | 1 | 69.4 | 86.7 | 19 / 35 | 5731 |
| 4 | 1 | 68.3 | 81.6 | 18 / 35 | 5700 |
| 5 | 1 | 71.4 | 89.5 | 24 / 35 | 6615 |
| 6 | 1 | 70.6 | 86.3 | 23 / 35 | 6235 |
| 7 | 1 | 71.7 | 92.1 | 25 / 35 | 6429 |
| 8 | 1 | 69.8 | 84.1 | 21 / 35 | 6253 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 68 | 85% |
| et.Predator 1.8 | 61 | 93% |
| cx.BlestPain 1.41 | 47 | 72% |
| ahf.NanoAndrew .4 | 14 | 100% |
| maribo.melee.BMV 0.1 | 5 | 80% |
| nic.Nicator 2.4 | 3 | 67% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 30 | 28% | 78 |
| oog.melee.Mercutio 1.0 | 27 | 25% | 80 |
| cx.BlestPain 1.41 | 25 | 23% | 66 |
| ahf.NanoAndrew .4 | 12 | 11% | 26 |
| maribo.melee.BMV 0.1 | 9 | 8% | 14 |
| nic.Nicator 2.4 | 3 | 3% | 7 |
| tex.Longbot 0.4 | 2 | 2% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 6 |

Posture (Hadur's M records, 267 rounds): 207474 melee ticks, 122770 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 67479 sent, 61108 reached their opponent, 12285 virtual hits (20.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26mtg against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 94.0 | 228 / 280 | 1.48 | 23.0% | 39317 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 23.0% | 228 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.4% | 19 |
| uji.DBH 1.1 | 2.5 | 13.0% | 7 |
| ratosh.Nobo 0.21 | 4.9 | 10.2% | 4 |
| sigterm.Sigterm 1.0 | 5.4 | 10.0% | 12 |
| spinnercat.Robovirus 2.718 | 5.4 | 10.0% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 6.4 | 9.0% | 4 |
| stelo.WangRobot 1.0 | 8.5 | 5.8% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 92.9 | 27 / 35 | 4797 |
| 2 | 1 | 71.4 | 95.4 | 31 / 35 | 4690 |
| 3 | 1 | 71.6 | 96.4 | 29 / 35 | 4778 |
| 4 | 1 | 70.7 | 93.9 | 26 / 35 | 4989 |
| 5 | 1 | 72.1 | 96.4 | 31 / 35 | 5119 |
| 6 | 1 | 71.2 | 92.1 | 30 / 35 | 5177 |
| 7 | 1 | 71.2 | 93.9 | 29 / 35 | 5147 |
| 8 | 1 | 69.4 | 90.7 | 25 / 35 | 4620 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 74 | 97% |
| agd.Mooserwirt2 2.7 | 65 | 94% |
| sigterm.Sigterm 1.0 | 40 | 90% |
| spinnercat.Robovirus 2.718 | 20 | 85% |
| ratosh.Nobo 0.21 | 19 | 95% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 100% |
| stelo.WangRobot 1.0 | 9 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 0% |

Hadur died in 52 of 280 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 15 | 29% | 74 |
| ratosh.Nobo 0.21 | 9 | 17% | 38 |
| sigterm.Sigterm 1.0 | 7 | 13% | 32 |
| spinnercat.Robovirus 2.718 | 7 | 13% | 29 |
| uji.DBH 1.1 | 6 | 12% | 49 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 12% | 35 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 4% | 10 |
| stelo.WangRobot 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 267 rounds): 171948 melee ticks, 75656 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 93 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 93 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 53000 sent, 47125 reached their opponent, 10007 virtual hits (21.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 99.4 | 271 / 280 | 1.06 | 23.4% | 55027 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 23.4% | 271 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.3% | 2 |
| mld.Infinity 2.2 | 3.8 | 11.4% | 1 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.2% | 1 |
| erdnis.Rover 0.3 | 4.3 | 10.7% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.5% | 1 |
| pac.ABC 2.1 | 7.5 | 6.6% | 2 |
| mbh.Mbh 0.1 | 7.5 | 7.1% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.6% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 99.4 | 34 / 35 | 6779 |
| 2 | 1 | 74.7 | 100.0 | 35 / 35 | 6997 |
| 3 | 1 | 74.9 | 100.0 | 35 / 35 | 6845 |
| 4 | 1 | 74.2 | 99.7 | 34 / 35 | 6602 |
| 5 | 1 | 74.8 | 99.7 | 34 / 35 | 7155 |
| 6 | 1 | 74.1 | 98.1 | 33 / 35 | 6738 |
| 7 | 1 | 75.1 | 100.0 | 35 / 35 | 7253 |
| 8 | 1 | 73.7 | 98.1 | 31 / 35 | 6658 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 145 | 99% |
| krillr.mini.JointStrike 2.0.0 | 45 | 98% |
| mld.Infinity 2.2 | 30 | 100% |
| erdnis.Rover 0.3 | 21 | 95% |
| patson.PatsonTestBot 1.0 | 20 | 95% |
| pac.ABC 2.1 | 10 | 90% |
| mbh.Mbh 0.1 | 3 | 100% |
| pbg.R2D2 1.0 | 3 | 67% |

Hadur died in 10 of 280 rounds, at a mean tick of 916. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 4 | 40% | 47 |
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 20% | 73 |
| patson.PatsonTestBot 1.0 | 1 | 10% | 32 |
| erdnis.Rover 0.3 | 1 | 10% | 26 |
| pac.ABC 2.1 | 1 | 10% | 21 |
| pbg.R2D2 1.0 | 1 | 10% | 14 |
| mld.Infinity 2.2 | 0 | 0% | 48 |
| mbh.Mbh 0.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 162625 melee ticks, 62387 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 53565 sent, 47267 reached their opponent, 10627 virtual hits (22.5% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.3 | 212 / 280 | 1.51 | 22.0% | 52776 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 22.0% | 212 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.1% | 37 |
| fwb.Nine 1.0.1 | 3.5 | 11.1% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.1 | 10.6% | 5 |
| catcat20.Rabbit 0.001 | 4.5 | 10.5% | 14 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.8% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.6% | 1 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 5.7% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.8% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.2 | 28 / 35 | 6457 |
| 2 | 1 | 72.9 | 94.6 | 26 / 35 | 6916 |
| 3 | 1 | 72.1 | 95.2 | 26 / 35 | 6300 |
| 4 | 1 | 74.2 | 98.7 | 31 / 35 | 6936 |
| 5 | 1 | 71.8 | 91.4 | 24 / 35 | 6516 |
| 6 | 1 | 73.6 | 97.5 | 29 / 35 | 6868 |
| 7 | 1 | 72.0 | 93.0 | 25 / 35 | 6498 |
| 8 | 1 | 71.1 | 88.9 | 23 / 35 | 6285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 118 | 81% |
| fwb.Nine 1.0.1 | 61 | 95% |
| catcat20.Rabbit 0.001 | 44 | 82% |
| nz.jdc.nano.GridFu 1.0 | 14 | 86% |
| m3thos.mini.Eva01 0.5.5 | 5 | 80% |
| djdjdj.NanoSkunk10 1.0 | 4 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 1037. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 39 | 57% | 134 |
| catcat20.Rabbit 0.001 | 13 | 19% | 62 |
| nz.jdc.nano.GridFu 1.0 | 5 | 7% | 29 |
| fwb.Nine 1.0.1 | 5 | 7% | 17 |
| bayen.nut.Squirrel 1.615 | 3 | 4% | 10 |
| ntc.ControlledChaos 1.1.4 | 2 | 3% | 4 |
| m3thos.mini.Eva01 0.5.5 | 1 | 1% | 14 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 8 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 205495 melee ticks, 96131 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63409 sent, 57146 reached their opponent, 12108 virtual hits (21.2% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 198 over 8 battles (24.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.2 | 215 / 280 | 1.53 | 21.7% | 50598 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.7% | 215 |
| eem.EvBot v4.6.16 | 2.0 | 15.7% | 44 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 13 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 12.0% | 5 |
| eld.Hmm 1.0 | 5.0 | 8.1% | 5 |
| oa.weak.BotherBot 0.1 | 6.1 | 7.4% | 0 |
| PSW.Relentless 0.1 | 7.8 | 6.0% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.8% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 95.6 | 27 / 35 | 6355 |
| 2 | 1 | 70.7 | 87.0 | 21 / 35 | 6252 |
| 3 | 1 | 73.0 | 95.2 | 27 / 35 | 6440 |
| 4 | 1 | 72.9 | 95.6 | 29 / 35 | 6148 |
| 5 | 1 | 73.2 | 95.6 | 27 / 35 | 6699 |
| 6 | 1 | 71.7 | 93.0 | 26 / 35 | 6109 |
| 7 | 1 | 73.3 | 98.1 | 31 / 35 | 6260 |
| 8 | 1 | 72.3 | 93.3 | 27 / 35 | 6335 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 160 | 86% |
| dummy.mini.Scimitar 1.01 | 44 | 95% |
| cf.RiO.RiOx 4.2.1 | 27 | 100% |
| eld.Hmm 1.0 | 12 | 58% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 1102. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 32 | 48% | 151 |
| dummy.mini.Scimitar 1.01 | 14 | 21% | 64 |
| cf.RiO.RiOx 4.2.1 | 8 | 12% | 37 |
| eld.Hmm 1.0 | 6 | 9% | 19 |
| PSW.Relentless 0.1 | 4 | 6% | 4 |
| oa.weak.BotherBot 0.1 | 1 | 1% | 2 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 224832 melee ticks, 115582 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64667 sent, 58347 reached their opponent, 9531 virtual hits (16.3% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26mtg against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.4 | 162 / 280 | 1.85 | 20.9% | 36208 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.9% | 162 |
| pe.SandboxDT 2.71m | 2.1 | 17.1% | 66 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.5% | 30 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 11.1% | 8 |
| yk.JahRoslav 1.1 | 6.5 | 6.7% | 0 |
| tad.Dalek98 0.98 | 7.1 | 6.0% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.5% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 92.1 | 21 / 35 | 4740 |
| 2 | 1 | 67.8 | 85.4 | 19 / 35 | 3928 |
| 3 | 1 | 69.0 | 87.9 | 20 / 35 | 4467 |
| 4 | 1 | 69.3 | 88.9 | 20 / 35 | 4377 |
| 5 | 1 | 69.3 | 89.3 | 21 / 35 | 4473 |
| 6 | 1 | 70.1 | 90.7 | 23 / 35 | 4787 |
| 7 | 1 | 70.1 | 89.6 | 20 / 35 | 4914 |
| 8 | 1 | 69.8 | 91.4 | 18 / 35 | 4522 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 85 | 65% |
| kvk.HebusLeTroll 0.35 | 60 | 75% |
| jlm.javaDisturbance 0.59 | 47 | 87% |
| bigpete.Stewie 1.0 | 18 | 83% |
| tad.Dalek98 0.98 | 2 | 100% |
| yk.JahRoslav 1.1 | 2 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 54 | 46% | 112 |
| kvk.HebusLeTroll 0.35 | 28 | 24% | 68 |
| jlm.javaDisturbance 0.59 | 20 | 17% | 62 |
| bigpete.Stewie 1.0 | 10 | 8% | 21 |
| yk.JahRoslav 1.1 | 3 | 3% | 7 |
| tad.Dalek98 0.98 | 3 | 3% | 6 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 205185 melee ticks, 81731 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 130 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 130 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59536 sent, 53880 reached their opponent, 7044 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 8 battles (28.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.0 | 248 / 280 | 1.27 | 22.9% | 55477 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 22.9% | 248 |
| pe.SandboxLump 1.52 | 2.0 | 15.8% | 21 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 9 |
| stelo.AreaTargetingBot 1.1 | 4.6 | 9.5% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 9.1% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.6% | 1 |
| cw.megas.Blade 0.8 | 6.3 | 8.2% | 0 |
| sample.Walls 1.0 | 7.9 | 7.3% | 0 |
| rrh.Iwillfindyou 2.0 | 9.1 | 3.2% | 0 |
| cli.WasteOfAmmo 1.0 | 9.9 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.8 | 32 / 35 | 6838 |
| 2 | 1 | 74.8 | 98.4 | 33 / 35 | 7134 |
| 3 | 1 | 74.2 | 97.1 | 30 / 35 | 7244 |
| 4 | 1 | 74.8 | 97.5 | 32 / 35 | 7057 |
| 5 | 1 | 73.0 | 93.3 | 31 / 35 | 6785 |
| 6 | 1 | 73.7 | 96.2 | 29 / 35 | 6694 |
| 7 | 1 | 73.8 | 96.8 | 29 / 35 | 7002 |
| 8 | 1 | 74.3 | 99.0 | 32 / 35 | 6723 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 134 | 94% |
| cre.Karolos 0.32 | 72 | 96% |
| stelo.RamTrackSurfer 1.2 | 22 | 100% |
| stelo.AreaTargetingBot 1.1 | 14 | 100% |
| sample.Walls 1.0 | 8 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 3 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 32 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 17 | 53% | 130 |
| cre.Karolos 0.32 | 9 | 28% | 68 |
| stelo.AreaTargetingBot 1.1 | 3 | 9% | 17 |
| sample.Walls 1.0 | 2 | 6% | 12 |
| stelo.RamTrackSurfer 1.2 | 1 | 3% | 24 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 11 |
| cw.megas.Blade 0.8 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 160238 melee ticks, 67912 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 88 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49597 sent, 43086 reached their opponent, 12165 virtual hits (28.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 84.3 | 137 / 280 | 2.41 | 17.7% | 35133 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 17.7% | 137 |
| rz.GlowBlowMelee 1.4 | 2.8 | 13.9% | 43 |
| florent.XSeries.X2 0.12 | 3.0 | 13.1% | 32 |
| davidalves.Phoenix 0.54 | 3.8 | 12.6% | 46 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.6% | 17 |
| oog.melee.Corsair 1.0 | 6.0 | 9.5% | 4 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.4% | 3 |
| lunchie.Lunchbox 0.93 | 8.0 | 5.9% | 1 |
| evd.X1 0.01 | 9.4 | 4.5% | 0 |
| as.FrankTheTank 1.3 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 84.8 | 16 / 35 | 4640 |
| 2 | 1 | 67.4 | 84.4 | 19 / 35 | 4306 |
| 3 | 1 | 66.4 | 82.2 | 17 / 35 | 4232 |
| 4 | 1 | 66.1 | 80.0 | 15 / 35 | 4440 |
| 5 | 1 | 68.9 | 90.2 | 19 / 35 | 4500 |
| 6 | 1 | 66.6 | 83.2 | 14 / 35 | 4458 |
| 7 | 1 | 65.5 | 80.3 | 15 / 35 | 4024 |
| 8 | 1 | 68.9 | 89.2 | 22 / 35 | 4533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 53 | 74% |
| davidalves.Phoenix 0.54 | 42 | 67% |
| pedersen.Ugluk 1.1.1 | 38 | 76% |
| florent.XSeries.X2 0.12 | 37 | 78% |
| oog.melee.Corsair 1.0 | 9 | 78% |
| stelo.SoJNanoMelee 1.1 | 4 | 75% |
| evd.X1 0.01 | 1 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 758. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 34 | 23% | 61 |
| rz.GlowBlowMelee 1.4 | 32 | 22% | 71 |
| florent.XSeries.X2 0.12 | 31 | 21% | 60 |
| pedersen.Ugluk 1.1.1 | 25 | 17% | 39 |
| oog.melee.Corsair 1.0 | 11 | 8% | 29 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 6 |
| evd.X1 0.01 | 3 | 2% | 5 |
| as.FrankTheTank 1.3 | 2 | 1% | 5 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 181663 melee ticks, 65682 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 59007 sent, 52364 reached their opponent, 9190 virtual hits (17.6% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.7 | 183 / 280 | 2.02 | 19.0% | 34461 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.0% | 183 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.8% | 30 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.5% | 22 |
| jdw.Hurricane 1.4 | 3.6 | 11.2% | 23 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.0% | 8 |
| ds.Oo 2.2 | 5.8 | 9.3% | 6 |
| awesomeness.Elite 1.0 | 7.3 | 7.7% | 4 |
| adt.Ar2 1.1 | 7.9 | 6.8% | 3 |
| gjr.Cephalosporin 0.1 | 8.6 | 6.0% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 86.7 | 21 / 35 | 4364 |
| 2 | 1 | 69.0 | 90.2 | 22 / 35 | 4260 |
| 3 | 1 | 69.5 | 92.4 | 28 / 35 | 4185 |
| 4 | 1 | 69.7 | 90.5 | 24 / 35 | 4743 |
| 5 | 1 | 69.3 | 88.9 | 24 / 35 | 4405 |
| 6 | 1 | 67.6 | 87.3 | 22 / 35 | 4037 |
| 7 | 1 | 71.2 | 96.2 | 28 / 35 | 4497 |
| 8 | 1 | 64.4 | 77.1 | 14 / 35 | 3970 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 74 | 85% |
| voidious.micro.BlitzBat 1.05 | 55 | 85% |
| jdw.Hurricane 1.4 | 42 | 76% |
| ds.Oo 2.2 | 16 | 88% |
| awesomeness.Elite 1.0 | 11 | 91% |
| gre.svman4.Morfeas 1.4.1 | 7 | 100% |
| gjr.Cephalosporin 0.1 | 5 | 100% |
| adt.Ar2 1.1 | 3 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 636. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 23 | 23% | 80 |
| voidious.micro.BlitzBat 1.05 | 22 | 22% | 57 |
| jdw.Hurricane 1.4 | 19 | 19% | 41 |
| ds.Oo 2.2 | 12 | 12% | 33 |
| awesomeness.Elite 1.0 | 9 | 9% | 22 |
| gre.svman4.Morfeas 1.4.1 | 6 | 6% | 20 |
| adt.Ar2 1.1 | 4 | 4% | 10 |
| gjr.Cephalosporin 0.1 | 3 | 3% | 11 |
| amk.ChumbaMini 0.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 161221 melee ticks, 39934 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 98 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56669 sent, 50156 reached their opponent, 7934 virtual hits (15.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 330 over 8 battles (41.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.2 | 206 / 280 | 1.61 | 21.4% | 53061 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.4% | 206 |
| ak.Fermat 2.0 | 2.0 | 14.6% | 33 |
| shu.nitro.LENIN .T34 | 3.6 | 12.2% | 23 |
| lrem.Spectre 0.4.4 | 3.8 | 12.0% | 8 |
| js.PinBall 1.6 | 4.6 | 11.0% | 6 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.5% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.8% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 91.4 | 22 / 35 | 6514 |
| 2 | 1 | 71.7 | 91.7 | 24 / 35 | 6300 |
| 3 | 1 | 72.3 | 92.1 | 25 / 35 | 6580 |
| 4 | 1 | 72.2 | 92.4 | 25 / 35 | 6585 |
| 5 | 1 | 74.0 | 95.6 | 27 / 35 | 7287 |
| 6 | 1 | 73.7 | 97.1 | 31 / 35 | 6671 |
| 7 | 1 | 72.4 | 93.0 | 26 / 35 | 6621 |
| 8 | 1 | 71.9 | 92.1 | 26 / 35 | 6503 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 81 | 80% |
| shu.nitro.LENIN .T34 | 62 | 85% |
| lrem.Spectre 0.4.4 | 56 | 91% |
| js.PinBall 1.6 | 22 | 95% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |
| gh.mini.GrubbmOne 1.0 | 3 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 32 | 43% | 97 |
| shu.nitro.LENIN .T34 | 18 | 24% | 76 |
| lrem.Spectre 0.4.4 | 14 | 19% | 48 |
| js.PinBall 1.6 | 6 | 8% | 31 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 5% | 17 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 7 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 199842 melee ticks, 68233 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 22 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 22 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63136 sent, 56738 reached their opponent, 12942 virtual hits (22.8% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 83.7 | 202 / 280 | 2.47 | 19.4% | 44155 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.1 | 19.4% | 202 |
| mk.Alpha 0.2.1 | 2.1 | 13.9% | 43 |
| EH.Eagle 1.0.6 | 2.9 | 11.2% | 6 |
| wee.Gem 1.8.4 | 4.9 | 9.6% | 13 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 9.0% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 6.0 | 9.0% | 4 |
| throxbot.ThroxBot 0.1 | 6.8 | 8.6% | 1 |
| joe.ADinosaur 1.0 | 7.3 | 8.4% | 1 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.7% | 4 |
| cs.Grudge 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 94.0 | 29 / 35 | 5553 |
| 2 | 1 | 72.0 | 96.2 | 33 / 35 | 5745 |
| 3 | 2 | 62.2 | 61.3 | 14 / 35 | 5055 |
| 4 | 1 | 73.1 | 96.5 | 30 / 35 | 6402 |
| 5 | 1 | 65.1 | 69.5 | 17 / 35 | 5381 |
| 6 | 1 | 70.9 | 95.9 | 30 / 35 | 4903 |
| 7 | 1 | 62.6 | 59.7 | 17 / 35 | 5436 |
| 8 | 1 | 72.5 | 96.2 | 32 / 35 | 5680 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 107 | 93% |
| EH.Eagle 1.0.6 | 46 | 98% |
| throxbot.ThroxBot 0.1 | 15 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 10 | 100% |
| wee.Gem 1.8.4 | 9 | 100% |
| joe.ADinosaur 1.0 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 83% |

Hadur died in 79 of 280 rounds, at a mean tick of 461. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 25 | 32% | 24 |
| mk.Alpha 0.2.1 | 16 | 20% | 98 |
| joe.ADinosaur 1.0 | 11 | 14% | 15 |
| EH.Eagle 1.0.6 | 7 | 9% | 55 |
| caimano.Furia_Ceca 0.22 | 7 | 9% | 17 |
| wee.Gem 1.8.4 | 6 | 8% | 19 |
| throxbot.ThroxBot 0.1 | 4 | 5% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 3% | 16 |
| sheldor.melee.nano.TestMelee 0.1 | 1 | 1% | 13 |

Posture (Hadur's M records, 266 rounds): 157598 melee ticks, 48326 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 52 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 52029 sent, 45708 reached their opponent, 10902 virtual hits (23.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 91.9 | 208 / 280 | 1.73 | 19.7% | 36254 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.7% | 208 |
| kid.test.NightFox .2 | 2.0 | 14.2% | 22 |
| uji.Antique 1.0 | 3.1 | 12.0% | 23 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.4% | 6 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 9.8% | 10 |
| amk.ChumbaWumba 0.3 | 6.4 | 8.3% | 2 |
| ahr.ice.Ice 1.0.2 | 6.8 | 7.7% | 6 |
| matt.advanced.Katana 1.0 | 8.4 | 6.5% | 2 |
| stelo.Lifestealer 1.0 | 9.0 | 5.8% | 1 |
| stelo.PianistNano 1.2 | 9.4 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.3 | 23 / 35 | 4944 |
| 2 | 1 | 69.2 | 90.8 | 25 / 35 | 4581 |
| 3 | 1 | 69.4 | 92.4 | 25 / 35 | 4334 |
| 4 | 1 | 69.1 | 89.8 | 25 / 35 | 4559 |
| 5 | 1 | 69.6 | 92.7 | 27 / 35 | 4461 |
| 6 | 1 | 68.1 | 87.9 | 23 / 35 | 4099 |
| 7 | 1 | 71.1 | 97.8 | 32 / 35 | 4543 |
| 8 | 1 | 70.5 | 95.2 | 28 / 35 | 4733 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 106 | 92% |
| uji.Antique 1.0 | 67 | 93% |
| pfvicm.Sobieski 7.2.3b | 16 | 81% |
| qohnil.blot.BlotBot 3.61 | 12 | 83% |
| amk.ChumbaWumba 0.3 | 10 | 90% |
| ahr.ice.Ice 1.0.2 | 8 | 75% |
| matt.advanced.Katana 1.0 | 6 | 83% |
| stelo.PianistNano 1.2 | 4 | 100% |
| stelo.Lifestealer 1.0 | 2 | 50% |

Hadur died in 75 of 280 rounds, at a mean tick of 719. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 19 | 25% | 87 |
| pfvicm.Sobieski 7.2.3b | 13 | 17% | 31 |
| kid.test.NightFox .2 | 12 | 16% | 56 |
| ahr.ice.Ice 1.0.2 | 9 | 12% | 24 |
| amk.ChumbaWumba 0.3 | 9 | 12% | 23 |
| qohnil.blot.BlotBot 3.61 | 7 | 9% | 34 |
| stelo.PianistNano 1.2 | 3 | 4% | 9 |
| stelo.Lifestealer 1.0 | 2 | 3% | 4 |
| matt.advanced.Katana 1.0 | 1 | 1% | 8 |

Posture (Hadur's M records, 265 rounds): 168093 melee ticks, 53014 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55866 sent, 49520 reached their opponent, 6819 virtual hits (13.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.6 | 173 / 280 | 1.94 | 20.1% | 41354 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.1% | 173 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 14.8% | 50 |
| deewiant.Anomaly 0.2 | 2.8 | 14.5% | 43 |
| myl.micro.Troodon 1.10 | 4.0 | 12.6% | 7 |
| jok.PheonixM 0.1.2 | 5.0 | 10.3% | 7 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.8% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.3% | 0 |
| DBall.Anarchy 0.1 | 8.8 | 4.8% | 0 |
| ap.Frederick 1.1 | 8.9 | 4.5% | 1 |
| jangs.ns51 1.0 | 9.1 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.7 | 25 / 35 | 5123 |
| 2 | 1 | 70.5 | 88.3 | 21 / 35 | 5146 |
| 3 | 1 | 70.9 | 89.8 | 22 / 35 | 5272 |
| 4 | 1 | 70.7 | 89.8 | 22 / 35 | 4972 |
| 5 | 1 | 69.6 | 87.3 | 18 / 35 | 5161 |
| 6 | 1 | 70.7 | 88.3 | 25 / 35 | 5117 |
| 7 | 1 | 70.8 | 88.9 | 20 / 35 | 5464 |
| 8 | 1 | 70.7 | 90.8 | 20 / 35 | 5099 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 94 | 81% |
| zyx.mega.YersiniaPestis 3.1 | 58 | 69% |
| myl.micro.Troodon 1.10 | 33 | 91% |
| jok.PheonixM 0.1.2 | 21 | 95% |
| ap.Frederick 1.1 | 3 | 100% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 42 | 39% | 112 |
| zyx.mega.YersiniaPestis 3.1 | 38 | 35% | 89 |
| myl.micro.Troodon 1.10 | 13 | 12% | 38 |
| jok.PheonixM 0.1.2 | 8 | 7% | 20 |
| fullsail.TimbotNoPrediction 1.0 | 4 | 4% | 7 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 9 |
| DBall.Anarchy 0.1 | 1 | 1% | 5 |

Posture (Hadur's M records, 265 rounds): 216342 melee ticks, 83526 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68462 sent, 61989 reached their opponent, 8940 virtual hits (14.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26mtg against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 79.8 | 109 / 280 | 2.62 | 18.5% | 34321 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 18.5% | 109 |
| darkcanuck.B26354 1.06 | 2.3 | 15.4% | 74 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.5% | 38 |
| oog.melee.Capulet 1.2 | 3.5 | 14.0% | 30 |
| intruder.PrairieWolf 2.61 | 5.4 | 10.0% | 15 |
| tripphippy.Alice 1.1 | 6.4 | 8.8% | 8 |
| ntc.Opposite 1.5 | 7.1 | 8.2% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.1 | 7.6% | 6 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 87.5 | 17 / 35 | 4719 |
| 2 | 1 | 66.1 | 81.8 | 15 / 35 | 4193 |
| 3 | 1 | 64.1 | 75.4 | 13 / 35 | 3890 |
| 4 | 1 | 64.1 | 74.6 | 11 / 35 | 4182 |
| 5 | 1 | 64.8 | 77.9 | 14 / 35 | 4100 |
| 6 | 1 | 68.3 | 83.6 | 16 / 35 | 4844 |
| 7 | 1 | 64.7 | 77.5 | 12 / 35 | 4131 |
| 8 | 1 | 65.4 | 80.0 | 11 / 35 | 4262 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 54 | 61% |
| oog.melee.Capulet 1.2 | 41 | 68% |
| stelo.PastFuture 2.3.2 | 34 | 62% |
| intruder.PrairieWolf 2.61 | 15 | 73% |
| tripphippy.Alice 1.1 | 10 | 90% |
| fowl3628800.LightningBolt 2.6.0 | 6 | 100% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 46 | 27% | 77 |
| oog.melee.Capulet 1.2 | 37 | 22% | 68 |
| stelo.PastFuture 2.3.2 | 37 | 22% | 60 |
| tripphippy.Alice 1.1 | 19 | 11% | 29 |
| intruder.PrairieWolf 2.61 | 13 | 8% | 23 |
| fowl3628800.LightningBolt 2.6.0 | 12 | 7% | 16 |
| ntc.Opposite 1.5 | 6 | 4% | 7 |
| GarmBox.Anger 1.0 | 1 | 1% | 0 |

Posture (Hadur's M records, 266 rounds): 205179 melee ticks, 58353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59651 sent, 53802 reached their opponent, 8802 virtual hits (16.4% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.2 | 112 / 280 | 2.60 | 17.0% | 32805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.5 | 17.1% | 97 |
| hadur117.Hadur 3.26mtg | 1.5 | 17.0% | 112 |
| gh.mini.Griezel 0.2 | 3.0 | 13.0% | 52 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.6% | 9 |
| spinnercat.micro.Tyger 0.1 | 5.0 | 11.1% | 9 |
| gh.nano.Grofvuil 0.2 | 5.9 | 9.0% | 2 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.3% | 1 |
| fm.mammillarias 1.3 | 8.8 | 5.2% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 83.2 | 14 / 35 | 3939 |
| 2 | 1 | 67.0 | 82.5 | 17 / 35 | 4298 |
| 3 | 2 | 64.6 | 77.5 | 11 / 35 | 3845 |
| 4 | 2 | 65.7 | 81.3 | 14 / 35 | 3848 |
| 5 | 1 | 68.5 | 88.3 | 16 / 35 | 4531 |
| 6 | 1 | 66.8 | 84.8 | 16 / 35 | 4111 |
| 7 | 1 | 66.2 | 80.3 | 12 / 35 | 4413 |
| 8 | 2 | 65.5 | 79.7 | 12 / 35 | 3820 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 72 | 67% |
| gh.mini.Griezel 0.2 | 45 | 60% |
| d414.nano.Quantum 1.0.0 | 22 | 100% |
| spinnercat.micro.Tyger 0.1 | 11 | 82% |
| gh.nano.Grofvuil 0.2 | 4 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 0% |

Hadur died in 168 of 280 rounds, at a mean tick of 824. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 54 | 32% | 109 |
| gh.mini.Griezel 0.2 | 53 | 32% | 83 |
| d414.nano.Quantum 1.0.0 | 25 | 15% | 38 |
| spinnercat.micro.Tyger 0.1 | 15 | 9% | 20 |
| gh.nano.Grofvuil 0.2 | 8 | 5% | 14 |
| fm.mammillarias 1.3 | 5 | 3% | 6 |
| timmit.nano.TimDog 0.33 | 4 | 2% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 201454 melee ticks, 55786 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 58 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64031 sent, 57305 reached their opponent, 8855 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 91.2 | 190 / 280 | 1.79 | 19.5% | 39368 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.5% | 190 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.3% | 43 |
| apc.botM 3.0 | 3.0 | 11.8% | 18 |
| lxx.ConceptA 0.8 | 4.5 | 10.6% | 5 |
| vjik.UnViolation 1.1 | 5.0 | 9.9% | 11 |
| bayen.UbaMicro 1.4 | 6.0 | 8.6% | 6 |
| panzer.Panzer 0.2 | 7.6 | 6.9% | 1 |
| yk.JahMicro 1.0 | 7.9 | 7.0% | 2 |
| conscience.Electron 1.3g | 8.4 | 6.4% | 0 |
| donjezza.Jezza 1.0 | 9.6 | 5.1% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.7 | 25 / 35 | 5315 |
| 2 | 1 | 70.2 | 94.0 | 23 / 35 | 5220 |
| 3 | 1 | 67.7 | 88.9 | 20 / 35 | 4560 |
| 4 | 1 | 68.9 | 90.8 | 24 / 35 | 4656 |
| 5 | 1 | 66.5 | 82.5 | 21 / 35 | 4447 |
| 6 | 1 | 70.9 | 97.1 | 28 / 35 | 5042 |
| 7 | 1 | 68.7 | 90.2 | 22 / 35 | 4692 |
| 8 | 1 | 70.7 | 94.6 | 27 / 35 | 5436 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 109 | 78% |
| apc.botM 3.0 | 52 | 83% |
| vjik.UnViolation 1.1 | 21 | 95% |
| bayen.UbaMicro 1.4 | 13 | 85% |
| lxx.ConceptA 0.8 | 12 | 83% |
| yk.JahMicro 1.0 | 11 | 91% |
| panzer.Panzer 0.2 | 6 | 100% |
| donjezza.Jezza 1.0 | 5 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 33 | 36% | 111 |
| lxx.ConceptA 0.8 | 20 | 22% | 29 |
| apc.botM 3.0 | 14 | 15% | 57 |
| bayen.UbaMicro 1.4 | 10 | 11% | 22 |
| conscience.Electron 1.3g | 5 | 5% | 6 |
| vjik.UnViolation 1.1 | 4 | 4% | 35 |
| yk.JahMicro 1.0 | 3 | 3% | 13 |
| donjezza.Jezza 1.0 | 1 | 1% | 4 |
| panzer.Panzer 0.2 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 164536 melee ticks, 68781 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 55040 sent, 48532 reached their opponent, 8309 virtual hits (17.1% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 8 battles (28.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.2 | 176 / 280 | 2.06 | 19.8% | 41956 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.8% | 176 |
| maribo.Quester 0.3 | 2.0 | 15.8% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.4% | 23 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 10.5% | 12 |
| labg.Cataclysm 2.05 | 5.0 | 10.3% | 18 |
| baal.nano.N 1.42 | 5.5 | 9.2% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 8.4% | 7 |
| zyx.micro.Ant 1.1 | 8.3 | 5.4% | 0 |
| sanja.First 0.1 | 8.8 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 81.6 | 17 / 35 | 5024 |
| 2 | 1 | 72.0 | 92.7 | 26 / 35 | 5709 |
| 3 | 1 | 69.6 | 87.3 | 20 / 35 | 5110 |
| 4 | 1 | 67.8 | 82.9 | 17 / 35 | 4770 |
| 5 | 1 | 70.5 | 91.1 | 22 / 35 | 5038 |
| 6 | 1 | 71.6 | 89.5 | 25 / 35 | 5987 |
| 7 | 1 | 69.2 | 86.3 | 22 / 35 | 4867 |
| 8 | 1 | 72.3 | 94.3 | 27 / 35 | 5451 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 93 | 87% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 44 | 82% |
| gre.svman4.Leonidas 1.3.2 | 28 | 96% |
| labg.Cataclysm 2.05 | 21 | 90% |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 67% |
| baal.nano.N 1.42 | 6 | 83% |
| zyx.micro.Ant 1.1 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 35 | 33% | 105 |
| gre.svman4.Leonidas 1.3.2 | 19 | 18% | 33 |
| labg.Cataclysm 2.05 | 15 | 14% | 39 |
| kinsen.melee.Angsaichmophobia 1.8c | 15 | 14% | 18 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 11 | 10% | 57 |
| baal.nano.N 1.42 | 7 | 7% | 14 |
| zyx.micro.Ant 1.1 | 3 | 3% | 11 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 217537 melee ticks, 74316 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 91 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69371 sent, 62716 reached their opponent, 8581 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 8 battles (24.9 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.9 | 143 / 280 | 2.00 | 19.2% | 44092 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.2% | 143 |
| kid.Gladiator .7.2 | 2.4 | 15.8% | 47 |
| stelo.Spread 0.9 | 2.6 | 15.9% | 60 |
| jcs.Seth 1.8 | 4.4 | 11.3% | 18 |
| tcf.Reach 3 | 4.6 | 11.0% | 10 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.5% | 1 |
| sample.VelociRobot 1.0 | 9.4 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.6 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 90.8 | 22 / 35 | 5925 |
| 2 | 1 | 68.6 | 85.7 | 16 / 35 | 4905 |
| 3 | 1 | 69.7 | 88.6 | 16 / 35 | 5361 |
| 4 | 1 | 70.5 | 91.4 | 18 / 35 | 5508 |
| 5 | 1 | 71.2 | 91.1 | 21 / 35 | 5854 |
| 6 | 1 | 68.8 | 84.8 | 15 / 35 | 5176 |
| 7 | 1 | 69.2 | 87.6 | 16 / 35 | 5070 |
| 8 | 1 | 71.6 | 91.1 | 19 / 35 | 6293 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 95 | 73% |
| kid.Gladiator .7.2 | 62 | 68% |
| jcs.Seth 1.8 | 32 | 69% |
| tcf.Reach 3 | 8 | 88% |
| cli.Dancer 1.1 | 2 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |
| ratosh.Wesco 1.4 | 1 | 0% |
| amk.Punbot.Punbot 0.01 | 1 | 0% |

Hadur died in 137 of 280 rounds, at a mean tick of 1020. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 53 | 39% | 86 |
| stelo.Spread 0.9 | 39 | 28% | 100 |
| jcs.Seth 1.8 | 19 | 14% | 49 |
| tcf.Reach 3 | 15 | 11% | 24 |
| ratosh.Wesco 1.4 | 6 | 4% | 8 |
| cli.Dancer 1.1 | 4 | 3% | 10 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 221313 melee ticks, 110080 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66948 sent, 60478 reached their opponent, 9623 virtual hits (15.9% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 190 over 8 battles (23.8 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 85.0 | 92 / 280 | 2.35 | 17.1% | 32956 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.9% | 154 |
| hadur117.Hadur 3.26mtg | 2.0 | 17.1% | 92 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.8% | 13 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.0% | 16 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 8 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.4 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.5% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 86.3 | 13 / 35 | 4272 |
| 2 | 2 | 65.6 | 81.6 | 8 / 35 | 3907 |
| 3 | 2 | 66.3 | 84.4 | 12 / 35 | 3985 |
| 4 | 2 | 64.7 | 80.3 | 9 / 35 | 3726 |
| 5 | 2 | 67.5 | 87.6 | 13 / 35 | 4301 |
| 6 | 2 | 68.1 | 87.6 | 15 / 35 | 4287 |
| 7 | 2 | 67.9 | 89.2 | 12 / 35 | 4306 |
| 8 | 2 | 66.7 | 83.2 | 10 / 35 | 4172 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 123 | 42% |
| dmh.robocode.robot.BlackDeath 9.2 | 23 | 61% |
| gh.mini.Gruwel 0.9 | 22 | 73% |
| rz.HawkOnFire 0.1 | 13 | 69% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 191 of 280 rounds, at a mean tick of 1092. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 110 | 58% | 168 |
| dmh.robocode.robot.BlackDeath 9.2 | 27 | 14% | 37 |
| rz.HawkOnFire 0.1 | 22 | 12% | 25 |
| gh.mini.Gruwel 0.9 | 19 | 10% | 35 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 6 |
| wit.Chuliath 1.0 | 3 | 2% | 4 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 3 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 270 rounds): 197960 melee ticks, 146083 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 33 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 59554 sent, 52917 reached their opponent, 7888 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.0 | 226 / 280 | 1.54 | 21.6% | 47232 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.6% | 226 |
| bzdp.Pansy 2.1 | 2.4 | 12.4% | 14 |
| alpha.RainingFire 1.0 | 2.9 | 12.2% | 15 |
| bvh.micro.Freya 0.3 | 4.9 | 10.4% | 6 |
| mz.Cork 0.1 | 5.3 | 10.4% | 10 |
| m3thos.Eva02 0.7.1 | 5.5 | 10.1% | 7 |
| bvh.mini.Fenrir 0.39 | 6.1 | 9.5% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.1 | 5.4% | 0 |
| dl.BetterWalls 1.0 | 8.9 | 4.8% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 90.2 | 27 / 35 | 5412 |
| 2 | 1 | 71.0 | 90.2 | 23 / 35 | 5947 |
| 3 | 1 | 73.1 | 97.8 | 32 / 35 | 5837 |
| 4 | 1 | 73.6 | 97.8 | 32 / 35 | 6396 |
| 5 | 1 | 71.8 | 92.1 | 27 / 35 | 6049 |
| 6 | 1 | 73.2 | 98.1 | 32 / 35 | 5974 |
| 7 | 1 | 71.3 | 91.1 | 26 / 35 | 5632 |
| 8 | 1 | 72.1 | 94.9 | 27 / 35 | 5985 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 65 | 94% |
| bvh.micro.Freya 0.3 | 49 | 94% |
| alpha.RainingFire 1.0 | 48 | 88% |
| mz.Cork 0.1 | 34 | 91% |
| m3thos.Eva02 0.7.1 | 23 | 87% |
| bvh.mini.Fenrir 0.39 | 22 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 764. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 19 | 35% | 68 |
| m3thos.Eva02 0.7.1 | 9 | 17% | 34 |
| bzdp.Pansy 2.1 | 8 | 15% | 62 |
| mz.Cork 0.1 | 7 | 13% | 37 |
| bvh.mini.Fenrir 0.39 | 6 | 11% | 20 |
| bvh.micro.Freya 0.3 | 5 | 9% | 40 |
| dl.BetterWalls 1.0 | 0 | 0% | 13 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 4 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 186937 melee ticks, 63694 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 81 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62836 sent, 56611 reached their opponent, 10857 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.8 | 219 / 280 | 1.92 | 19.9% | 47397 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.9% | 219 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.3 | 10.3% | 9 |
| germ.TheMind .2 | 4.4 | 9.8% | 9 |
| stelo.UntouchableNano 1.3 | 5.3 | 9.4% | 14 |
| EBBU.Sim2 1.02 | 5.3 | 9.5% | 4 |
| agrach.Dalek 1.0 | 5.6 | 9.1% | 13 |
| lmk.ACPFinal 0.1 | 5.8 | 8.9% | 5 |
| mn.nano.perceptual.Impact 1.3.0 | 6.4 | 8.6% | 4 |
| mb.Beast 0.1 | 8.4 | 7.8% | 3 |
| skm.Ryubot 1.0 | 9.8 | 6.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 92.1 | 29 / 35 | 6203 |
| 2 | 1 | 69.9 | 90.8 | 29 / 35 | 6101 |
| 3 | 1 | 67.9 | 85.1 | 25 / 35 | 5714 |
| 4 | 1 | 68.0 | 85.4 | 26 / 35 | 5786 |
| 5 | 1 | 70.0 | 93.0 | 28 / 35 | 6027 |
| 6 | 1 | 68.3 | 88.9 | 25 / 35 | 5640 |
| 7 | 1 | 69.6 | 90.8 | 26 / 35 | 6011 |
| 8 | 1 | 70.1 | 92.4 | 31 / 35 | 5915 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 44 | 86% |
| EBBU.Sim2 1.02 | 36 | 100% |
| agrach.Dalek 1.0 | 30 | 93% |
| germ.TheMind .2 | 28 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 25 | 92% |
| mb.Beast 0.1 | 22 | 95% |
| lmk.ACPFinal 0.1 | 22 | 95% |
| skm.Ryubot 1.0 | 18 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 5 | 80% |

Hadur died in 62 of 280 rounds, at a mean tick of 420. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 20 | 32% | 26 |
| stelo.UntouchableNano 1.3 | 13 | 21% | 47 |
| lmk.ACPFinal 0.1 | 7 | 11% | 33 |
| agrach.Dalek 1.0 | 6 | 10% | 50 |
| mb.Beast 0.1 | 5 | 8% | 22 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4 | 6% | 40 |
| germ.TheMind .2 | 4 | 6% | 25 |
| EBBU.Sim2 1.02 | 3 | 5% | 30 |
| skm.Ryubot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 125540 melee ticks, 33229 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 41235 sent, 35150 reached their opponent, 9649 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 89.3 | 174 / 280 | 1.96 | 19.1% | 39355 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 19.1% | 174 |
| justin.Mallais 14.0 | 2.1 | 15.4% | 53 |
| bvh.mini.Freya 0.55 | 2.9 | 13.3% | 17 |
| bts.mega.Gnarly 1.4 | 4.5 | 11.2% | 18 |
| cs.Wren 1.0 | 4.6 | 10.7% | 9 |
| kdf.KoulDestroyer 1.0 | 6.0 | 9.4% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.5% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.1 | 5.6% | 2 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.7 | 25 / 35 | 5139 |
| 2 | 1 | 67.6 | 83.8 | 17 / 35 | 4950 |
| 3 | 1 | 69.6 | 88.6 | 23 / 35 | 4999 |
| 4 | 1 | 70.2 | 91.1 | 22 / 35 | 5062 |
| 5 | 1 | 69.2 | 88.9 | 21 / 35 | 4666 |
| 6 | 1 | 68.8 | 89.2 | 21 / 35 | 4580 |
| 7 | 1 | 69.6 | 87.9 | 23 / 35 | 5134 |
| 8 | 1 | 69.4 | 92.1 | 22 / 35 | 4825 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 100 | 80% |
| bts.mega.Gnarly 1.4 | 35 | 77% |
| bvh.mini.Freya 0.55 | 34 | 82% |
| cs.Wren 1.0 | 28 | 82% |
| kdf.KoulDestroyer 1.0 | 11 | 91% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 0% |

Hadur died in 108 of 280 rounds, at a mean tick of 744. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 36 | 33% | 114 |
| bts.mega.Gnarly 1.4 | 21 | 19% | 51 |
| bvh.mini.Freya 0.55 | 18 | 17% | 45 |
| cs.Wren 1.0 | 17 | 16% | 32 |
| kdf.KoulDestroyer 1.0 | 8 | 7% | 20 |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 5% | 11 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 4 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 180572 melee ticks, 59700 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57741 sent, 50913 reached their opponent, 10283 virtual hits (20.2% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26mtg against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 93.1 | 196 / 280 | 1.55 | 23.0% | 46922 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 23.0% | 196 |
| bvh.fry.Freya 0.82 | 2.0 | 16.1% | 13 |
| az.Ololobot 0.2.4 | 3.0 | 14.4% | 64 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.8% | 2 |
| gimp.GimpBot 0.1 | 5.3 | 8.8% | 2 |
| apollokidd.ApolloKidd 0.9 | 6.1 | 8.1% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.6 | 7.9% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.5% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 9.0 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.2 | 25 / 35 | 5935 |
| 2 | 1 | 70.8 | 92.9 | 25 / 35 | 5803 |
| 3 | 1 | 71.7 | 93.2 | 22 / 35 | 6126 |
| 4 | 1 | 69.9 | 90.4 | 20 / 35 | 5526 |
| 5 | 1 | 71.1 | 92.9 | 25 / 35 | 5751 |
| 6 | 1 | 72.9 | 98.6 | 31 / 35 | 6155 |
| 7 | 1 | 71.1 | 92.9 | 22 / 35 | 5868 |
| 8 | 1 | 71.1 | 91.1 | 26 / 35 | 5758 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 118 | 70% |
| bvh.fry.Freya 0.82 | 90 | 89% |
| winamp32.micro.MicroMacro 1.0 | 14 | 93% |
| gimp.GimpBot 0.1 | 8 | 88% |
| apollokidd.ApolloKidd 0.9 | 7 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 5 | 80% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 1206. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 39 | 45% | 122 |
| bvh.fry.Freya 0.82 | 29 | 33% | 83 |
| winamp32.micro.MicroMacro 1.0 | 5 | 6% | 28 |
| gimp.GimpBot 0.1 | 5 | 6% | 18 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 6% | 9 |
| apollokidd.ApolloKidd 0.9 | 3 | 3% | 14 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 205347 melee ticks, 124062 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59521 sent, 53719 reached their opponent, 9471 virtual hits (17.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.4 | 199 / 280 | 1.68 | 20.9% | 44844 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.9% | 199 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 31 |
| kano.gamma.KanoGamma 1.8 | 3.4 | 12.7% | 18 |
| mz.AntiGrav 1.0 | 4.4 | 10.7% | 9 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.4% | 13 |
| stelo.Randomness 1.0 | 6.1 | 8.9% | 8 |
| alpha.BlackIce 1.0 | 6.4 | 8.8% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.8% | 0 |
| sample.Corners 1.0 | 9.9 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 93.0 | 27 / 35 | 6063 |
| 2 | 1 | 70.9 | 92.1 | 22 / 35 | 5470 |
| 3 | 1 | 71.2 | 91.4 | 26 / 35 | 5450 |
| 4 | 1 | 70.9 | 90.2 | 23 / 35 | 5406 |
| 5 | 1 | 71.5 | 92.4 | 25 / 35 | 5721 |
| 6 | 1 | 71.6 | 92.7 | 24 / 35 | 5602 |
| 7 | 1 | 71.7 | 94.3 | 27 / 35 | 5304 |
| 8 | 1 | 72.1 | 93.3 | 25 / 35 | 5828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 100 | 89% |
| kano.gamma.KanoGamma 1.8 | 61 | 80% |
| mz.AntiGrav 1.0 | 27 | 93% |
| Polkwane.SmashMelee 1.0 | 19 | 84% |
| stelo.Randomness 1.0 | 13 | 85% |
| alpha.BlackIce 1.0 | 7 | 86% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 875. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 25 | 31% | 90 |
| kano.gamma.KanoGamma 1.8 | 18 | 22% | 66 |
| Polkwane.SmashMelee 1.0 | 13 | 16% | 29 |
| stelo.Randomness 1.0 | 12 | 15% | 37 |
| mz.AntiGrav 1.0 | 5 | 6% | 19 |
| alpha.BlackIce 1.0 | 4 | 5% | 21 |
| amk.superstrike.SuperStrike 0.3 | 3 | 4% | 9 |
| sample.Corners 1.0 | 1 | 1% | 2 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 266 rounds): 196653 melee ticks, 65923 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 138 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 138 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63179 sent, 56482 reached their opponent, 10935 virtual hits (19.4% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 8 battles (22.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 86.5 | 151 / 280 | 2.21 | 18.4% | 36962 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 18.4% | 151 |
| eem.EvBotNG v12.8 | 2.0 | 16.4% | 92 |
| ary.Swarm 1.1 | 3.5 | 12.7% | 9 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 13.0% | 12 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.1% | 14 |
| shrub.Silver v048 | 6.0 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 6.9% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.6% | 1 |
| jsal.Jsalbot 1.0 | 8.8 | 5.1% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 86.7 | 17 / 35 | 4500 |
| 2 | 1 | 68.4 | 83.5 | 18 / 35 | 4886 |
| 3 | 1 | 68.3 | 86.0 | 19 / 35 | 4185 |
| 4 | 1 | 68.6 | 87.0 | 18 / 35 | 4608 |
| 5 | 1 | 69.2 | 86.7 | 19 / 35 | 4829 |
| 6 | 1 | 69.1 | 85.4 | 24 / 35 | 4582 |
| 7 | 1 | 69.6 | 90.5 | 18 / 35 | 4787 |
| 8 | 1 | 68.5 | 86.3 | 18 / 35 | 4585 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 107 | 69% |
| lessonz.robocode.Oz 0.5.0 | 38 | 92% |
| ary.Swarm 1.1 | 24 | 96% |
| simonton.nano.MeleeSeed 1.8 | 15 | 87% |
| shrub.Silver v048 | 4 | 100% |
| jsal.Jsalbot 1.0 | 2 | 100% |

Hadur died in 129 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 63 | 49% | 135 |
| lessonz.robocode.Oz 0.5.0 | 27 | 21% | 45 |
| ary.Swarm 1.1 | 18 | 14% | 47 |
| simonton.nano.MeleeSeed 1.8 | 12 | 9% | 28 |
| shrub.Silver v048 | 5 | 4% | 11 |
| jsal.Jsalbot 1.0 | 2 | 2% | 5 |
| stelo.Mirror 1.1 | 1 | 1% | 4 |
| zyx.nano.Ant 1.1 | 1 | 1% | 1 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 203244 melee ticks, 91793 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 59 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64543 sent, 57869 reached their opponent, 8394 virtual hits (14.5% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 229 over 8 battles (28.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.7 | 199 / 280 | 1.65 | 21.0% | 49429 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.0% | 199 |
| wompi.Wallaby 5.1 | 2.0 | 15.0% | 31 |
| ara.Shera 0.88 | 3.5 | 13.0% | 31 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 13.3% | 18 |
| amz.NanoClone 1.41 | 5.0 | 9.1% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.9% | 3 |
| maribo.IotaCT 1.1 | 7.0 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 7.6 | 5.9% | 0 |
| mme.NikeEnhanced 2.0 | 8.6 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 91.1 | 23 / 35 | 5823 |
| 2 | 1 | 71.9 | 93.0 | 25 / 35 | 6407 |
| 3 | 1 | 71.7 | 93.0 | 25 / 35 | 6262 |
| 4 | 1 | 70.3 | 89.5 | 22 / 35 | 5759 |
| 5 | 1 | 71.6 | 92.1 | 24 / 35 | 6161 |
| 6 | 1 | 72.1 | 94.9 | 28 / 35 | 6010 |
| 7 | 1 | 72.1 | 93.3 | 25 / 35 | 6644 |
| 8 | 1 | 72.3 | 94.9 | 27 / 35 | 6363 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 118 | 94% |
| maribo.mini.MiniQuester 0.1 | 53 | 92% |
| ara.Shera 0.88 | 38 | 76% |
| dsw.StaticD 1.0 | 5 | 100% |
| amz.NanoClone 1.41 | 4 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 37 | 45% | 129 |
| ara.Shera 0.88 | 24 | 29% | 62 |
| maribo.mini.MiniQuester 0.1 | 13 | 16% | 63 |
| maribo.IotaCT 1.1 | 3 | 4% | 6 |
| amz.NanoClone 1.41 | 2 | 2% | 6 |
| dsw.StaticD 1.0 | 1 | 1% | 10 |
| mme.NikeEnhanced 2.0 | 1 | 1% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 215427 melee ticks, 65569 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 244 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 36 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 66365 sent, 59846 reached their opponent, 11171 virtual hits (18.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 83.3 | 84 / 280 | 2.50 | 17.2% | 36960 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 20.2% | 169 |
| hadur117.Hadur 3.26mtg | 1.9 | 17.2% | 84 |
| brainfade.melee.Dusk 0.44 | 3.5 | 11.9% | 15 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.3% | 7 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.9% | 4 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.7% | 2 |
| jab.DiamondStealer 5 | 7.4 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.2% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.8% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 83.2 | 7 / 35 | 4336 |
| 2 | 2 | 68.5 | 84.8 | 12 / 35 | 4751 |
| 3 | 2 | 67.6 | 80.3 | 11 / 35 | 4568 |
| 4 | 2 | 67.8 | 84.4 | 10 / 35 | 4599 |
| 5 | 2 | 65.4 | 75.6 | 9 / 35 | 4203 |
| 6 | 1 | 70.6 | 90.5 | 14 / 35 | 5305 |
| 7 | 2 | 67.9 | 83.2 | 11 / 35 | 4507 |
| 8 | 2 | 68.2 | 84.4 | 10 / 35 | 4691 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 124 | 36% |
| brainfade.melee.Dusk 0.44 | 31 | 71% |
| dummy.micro.Sparrow 2.5 | 12 | 92% |
| wcsv.melee.EngineerMelee 0.1 | 9 | 67% |
| Krabb.akim2.Akim2 1.1b | 1 | 0% |

Hadur died in 199 of 280 rounds, at a mean tick of 1591. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 119 | 60% | 166 |
| brainfade.melee.Dusk 0.44 | 34 | 17% | 54 |
| dummy.micro.Sparrow 2.5 | 16 | 8% | 23 |
| wcsv.melee.EngineerMelee 0.1 | 13 | 7% | 18 |
| Krabb.akim2.Akim2 1.1b | 6 | 3% | 8 |
| mz.NanoGod 2.02 | 5 | 3% | 5 |
| jab.DiamondStealer 5 | 3 | 2% | 5 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 205025 melee ticks, 263094 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 62900 sent, 56252 reached their opponent, 8799 virtual hits (15.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 229 over 8 battles (28.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.9 | 209 / 280 | 1.55 | 21.6% | 50044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 21.6% | 209 |
| stelo.Liblix 0.3.1 | 2.4 | 15.1% | 40 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.4% | 23 |
| jwirde.Gort 2.0 | 4.5 | 9.3% | 8 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.6% | 0 |
| disan.Chair 2.2.0 | 6.8 | 7.2% | 0 |
| stf.PanzerGeneral 0.1 | 7.1 | 7.0% | 0 |
| wompi.Quokka 1.6 | 7.1 | 7.0% | 1 |
| sample.Crazy 1.0 | 9.5 | 4.3% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 24 / 35 | 6230 |
| 2 | 1 | 72.3 | 93.0 | 28 / 35 | 6245 |
| 3 | 1 | 72.9 | 95.6 | 27 / 35 | 6362 |
| 4 | 1 | 71.4 | 91.1 | 21 / 35 | 6219 |
| 5 | 1 | 73.7 | 97.8 | 30 / 35 | 6606 |
| 6 | 1 | 70.9 | 89.2 | 25 / 35 | 5816 |
| 7 | 1 | 72.3 | 94.3 | 25 / 35 | 6385 |
| 8 | 1 | 73.2 | 97.1 | 29 / 35 | 6181 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 120 | 86% |
| tzu.TheArtOfWar 1.2 | 100 | 84% |
| jwirde.Gort 2.0 | 8 | 88% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 100% |
| disan.Chair 2.2.0 | 5 | 100% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tzu.TheArtOfWar 1.2 | 28 | 39% | 85 |
| stelo.Liblix 0.3.1 | 26 | 36% | 132 |
| jwirde.Gort 2.0 | 9 | 13% | 26 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 6% | 10 |
| wompi.Quokka 1.6 | 2 | 3% | 8 |
| stf.PanzerGeneral 0.1 | 1 | 1% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 4 |
| disan.Chair 2.2.0 | 0 | 0% | 6 |
| sample.Crazy 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 198175 melee ticks, 80840 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66520 sent, 60349 reached their opponent, 11997 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.4 | 155 / 280 | 2.04 | 20.2% | 46607 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.0 | 20.2% | 155 |
| jje.BagPuss 1.2 | 2.6 | 12.2% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.5% | 91 |
| sul.Lunar 1.1 | 4.0 | 10.8% | 16 |
| myl.nano.Graviton 1.10 | 4.3 | 10.7% | 5 |
| pez.mini.ChironexFleckeri 0.5 | 6.6 | 8.7% | 2 |
| hvilela.HVilela 0.9 | 7.0 | 8.3% | 1 |
| fm.claire 1.7 | 7.3 | 8.2% | 0 |
| wit.Deep7 2.0 | 9.1 | 5.0% | 0 |
| abud.ThirdRobo 1.0 | 9.9 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 88.9 | 23 / 35 | 6624 |
| 2 | 1 | 71.2 | 89.2 | 18 / 35 | 6439 |
| 3 | 1 | 69.7 | 89.8 | 19 / 35 | 5280 |
| 4 | 1 | 70.5 | 89.2 | 22 / 35 | 5897 |
| 5 | 1 | 68.8 | 87.6 | 16 / 35 | 5295 |
| 6 | 1 | 67.8 | 81.9 | 17 / 35 | 5383 |
| 7 | 1 | 71.2 | 92.1 | 22 / 35 | 5871 |
| 8 | 1 | 70.2 | 88.6 | 18 / 35 | 5818 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 89 | 52% |
| sul.Lunar 1.1 | 34 | 94% |
| myl.nano.Graviton 1.10 | 32 | 91% |
| jje.BagPuss 1.2 | 27 | 93% |
| pez.mini.ChironexFleckeri 0.5 | 14 | 93% |
| wit.Deep7 2.0 | 5 | 100% |
| fm.claire 1.7 | 3 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |
| hvilela.HVilela 0.9 | 1 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 1494. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 42% | 0 |
| jje.BagPuss 1.2 | 22 | 18% | 78 |
| sul.Lunar 1.1 | 16 | 13% | 69 |
| myl.nano.Graviton 1.10 | 16 | 13% | 56 |
| pez.mini.ChironexFleckeri 0.5 | 8 | 6% | 33 |
| hvilela.HVilela 0.9 | 4 | 3% | 12 |
| fm.claire 1.7 | 4 | 3% | 11 |
| wit.Deep7 2.0 | 2 | 2% | 15 |
| abud.ThirdRobo 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 262136 melee ticks, 112497 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 86 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 77772 sent, 71244 reached their opponent, 9902 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26mtg against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 148 over 8 battles (18.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 84.7 | 100 / 280 | 2.38 | 17.2% | 35760 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26mtg | 1.6 | 17.2% | 100 |
| kc.mini.Mirage 0.2 | 1.9 | 17.0% | 75 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.7% | 94 |
| mz.MicroSheep 1.0 | 4.4 | 10.5% | 2 |
| cx.Princess 1.0 | 4.9 | 9.8% | 9 |
| sadoner.killer 0.2 | 5.8 | 9.0% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 6.9% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.4 | 5.1% | 0 |
| kurios.DOSexe .9a | 8.6 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 82.9 | 14 / 35 | 4594 |
| 2 | 2 | 66.8 | 85.1 | 11 / 35 | 4351 |
| 3 | 1 | 66.9 | 84.4 | 12 / 35 | 4595 |
| 4 | 1 | 68.5 | 88.3 | 19 / 35 | 4444 |
| 5 | 3 | 65.9 | 81.3 | 7 / 35 | 4175 |
| 6 | 1 | 68.2 | 87.3 | 15 / 35 | 4690 |
| 7 | 3 | 65.5 | 81.0 | 7 / 35 | 4138 |
| 8 | 1 | 68.4 | 87.6 | 15 / 35 | 4773 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 80 | 68% |
| rsalesc.melee.Medina 0.4.5 | 52 | 46% |
| mz.MicroSheep 1.0 | 12 | 92% |
| cx.Princess 1.0 | 11 | 82% |
| arthord.NanoSatanMelee Beta | 1 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 180 of 280 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 80 | 44% | 134 |
| rsalesc.melee.Medina 0.4.5 | 61 | 34% | 89 |
| cx.Princess 1.0 | 14 | 8% | 16 |
| sadoner.killer 0.2 | 11 | 6% | 12 |
| arthord.NanoSatanMelee Beta | 9 | 5% | 10 |
| mz.MicroSheep 1.0 | 4 | 2% | 17 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 209673 melee ticks, 75326 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58756 sent, 52107 reached their opponent, 7528 virtual hits (14.4% of those reached).

